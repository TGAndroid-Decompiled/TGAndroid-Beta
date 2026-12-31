package defpackage;

import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.util.ArrayList;
public abstract class i8i {
    public static wa3 a(File file, ds9 ds9Var, long j, long j2, boolean z, rs9 rs9Var) {
        MediaFormat mediaFormat;
        long j3;
        long j4;
        String str;
        String str2;
        MediaFormat mediaFormat2;
        boolean z2;
        ds9 ds9Var2 = ds9Var;
        long max = Math.max(0L, j * 1000);
        long max2 = Math.max(max, j2 * 1000);
        MediaExtractor mediaExtractor = new MediaExtractor();
        try {
            mediaExtractor.setDataSource(file.getAbsolutePath());
            int d = d(mediaExtractor, true);
            int d2 = d(mediaExtractor, false);
            if (d >= 0 && (!z || d2 >= 0)) {
                MediaFormat trackFormat = mediaExtractor.getTrackFormat(d);
                if (z) {
                    mediaFormat = mediaExtractor.getTrackFormat(d2);
                } else {
                    mediaFormat = null;
                }
                mediaExtractor.release();
                byte b = rs9Var.d;
                synchronized (ds9Var) {
                    ds9Var2.u = b;
                }
                if (mediaFormat != null) {
                    ds9Var2.o(mediaFormat, false);
                }
                mediaExtractor = new MediaExtractor();
                try {
                    mediaExtractor.setDataSource(file.getAbsolutePath());
                    int d3 = d(mediaExtractor, true);
                    long j5 = Long.MAX_VALUE;
                    if (d3 >= 0) {
                        mediaExtractor.selectTrack(d3);
                        j3 = Long.MIN_VALUE;
                        while (true) {
                            if (mediaExtractor.getSampleTime() < 0) {
                                break;
                            }
                            long sampleTime = mediaExtractor.getSampleTime();
                            if ((mediaExtractor.getSampleFlags() & 1) != 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (sampleTime >= max2) {
                                break;
                            }
                            if (z2) {
                                if (sampleTime <= max) {
                                    j3 = sampleTime;
                                } else {
                                    j5 = sampleTime;
                                    break;
                                }
                            }
                            mediaExtractor.advance();
                        }
                    } else {
                        j3 = Long.MIN_VALUE;
                    }
                    mediaExtractor.release();
                    long[] jArr = {j3, j5};
                    long j6 = jArr[0];
                    long j7 = jArr[1];
                    if (j6 != Long.MIN_VALUE) {
                        if (j6 == max) {
                            ds9Var2.o(trackFormat, true);
                            b(file, ds9Var2, max, max, max2);
                            str2 = "copy";
                            j4 = 0;
                        } else {
                            long min = Math.min(j7, max2);
                            c27 c27Var = new c27((byte) 15);
                            j4 = 0;
                            j8i.c(file, j6, max, min, rs9Var.a, rs9Var.b, rs9Var.c, rs9Var.d, c27Var);
                            if (((MediaFormat) c27Var.d) != null && !((ArrayList) c27Var.b).isEmpty()) {
                                boolean n = ds9.n(trackFormat, (MediaFormat) c27Var.d, "csd-0", "csd-1");
                                if (min >= max2) {
                                    if (n) {
                                        mediaFormat2 = trackFormat;
                                    } else {
                                        mediaFormat2 = (MediaFormat) c27Var.d;
                                    }
                                    ds9Var2.o(mediaFormat2, true);
                                    e(ds9Var2, c27Var, max);
                                    str2 = "reencode-range-in-gop";
                                    max = max;
                                } else {
                                    if (n) {
                                        ds9Var2.o(trackFormat, true);
                                        e(ds9Var2, c27Var, max);
                                        b(file, ds9Var2, j7, max, max2);
                                        max = max;
                                        str = "reencode-head";
                                    } else {
                                        max = max;
                                        j8i.c(file, j6, max, max2, rs9Var.a, rs9Var.b, rs9Var.c, rs9Var.d, new hh2(ds9Var2, max, (byte) 7));
                                        str = "reencode-all";
                                    }
                                    str2 = str;
                                }
                            } else {
                                qf6.o("Re-encoded trim start produced no frames");
                                return null;
                            }
                        }
                        if (z) {
                            mediaExtractor = new MediaExtractor();
                            MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
                            ByteBuffer allocateDirect = ByteBuffer.allocateDirect(2097152);
                            try {
                                mediaExtractor.setDataSource(file.getAbsolutePath());
                                int d4 = d(mediaExtractor, false);
                                if (d4 >= 0) {
                                    mediaExtractor.selectTrack(d4);
                                    mediaExtractor.seekTo(max, 2);
                                    while (mediaExtractor.getSampleTime() >= j4 && mediaExtractor.getSampleTime() < max) {
                                        mediaExtractor.advance();
                                    }
                                    while (mediaExtractor.getSampleTime() >= j4 && mediaExtractor.getSampleTime() < max2) {
                                        allocateDirect.clear();
                                        int readSampleData = mediaExtractor.readSampleData(allocateDirect, 0);
                                        if (readSampleData < 0) {
                                            break;
                                        }
                                        bufferInfo.set(0, readSampleData, mediaExtractor.getSampleTime(), mediaExtractor.getSampleFlags());
                                        ds9Var2.r(false, allocateDirect, bufferInfo, -max);
                                        mediaExtractor.advance();
                                        ds9Var2 = ds9Var;
                                    }
                                } else {
                                    throw new IOException("Source track disappeared");
                                }
                            } finally {
                            }
                        }
                        return new wa3(max / 1000, ds9Var.h(), str2);
                    }
                    qf6.o("Trim range has no video sync sample");
                    return null;
                } finally {
                }
            }
            throw new IOException("Source file has no required tracks");
        } finally {
        }
    }

    public static void b(File file, ds9 ds9Var, long j, long j2, long j3) {
        ByteBuffer byteBuffer;
        MediaCodec.BufferInfo bufferInfo;
        ds9 ds9Var2;
        MediaExtractor mediaExtractor = new MediaExtractor();
        MediaCodec.BufferInfo bufferInfo2 = new MediaCodec.BufferInfo();
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(2097152);
        try {
            mediaExtractor.setDataSource(file.getAbsolutePath());
            int d = d(mediaExtractor, true);
            if (d >= 0) {
                mediaExtractor.selectTrack(d);
                mediaExtractor.seekTo(j, 0);
                while (mediaExtractor.getSampleTime() >= 0) {
                    long sampleTime = mediaExtractor.getSampleTime();
                    if (sampleTime >= j3) {
                        break;
                    }
                    if (sampleTime >= j) {
                        allocateDirect.clear();
                        int readSampleData = mediaExtractor.readSampleData(allocateDirect, 0);
                        if (readSampleData < 0) {
                            break;
                        }
                        bufferInfo2.set(0, readSampleData, sampleTime, mediaExtractor.getSampleFlags());
                        byteBuffer = allocateDirect;
                        bufferInfo = bufferInfo2;
                        ds9Var2 = ds9Var;
                        ds9Var2.r(true, byteBuffer, bufferInfo, -j2);
                    } else {
                        byteBuffer = allocateDirect;
                        bufferInfo = bufferInfo2;
                        ds9Var2 = ds9Var;
                    }
                    mediaExtractor.advance();
                    ds9Var = ds9Var2;
                    allocateDirect = byteBuffer;
                    bufferInfo2 = bufferInfo;
                }
                return;
            }
            throw new IOException("Source track disappeared");
        } finally {
            mediaExtractor.release();
        }
    }

    public static void c(File file) {
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            randomAccessFile.setLength(0L);
            randomAccessFile.close();
        } catch (IOException unused) {
        }
        if (file.exists()) {
            file.delete();
        }
    }

    public static int d(MediaExtractor mediaExtractor, boolean z) {
        String str;
        if (z) {
            str = "video/";
        } else {
            str = "audio/";
        }
        for (int i = 0; i < mediaExtractor.getTrackCount(); i++) {
            String string = mediaExtractor.getTrackFormat(i).getString("mime");
            if (string != null && string.startsWith(str)) {
                return i;
            }
        }
        return -1;
    }

    public static void e(ds9 ds9Var, c27 c27Var, long j) {
        ArrayList arrayList = (ArrayList) c27Var.b;
        for (int i = 0; i < arrayList.size(); i++) {
            ds9Var.r(true, (ByteBuffer) arrayList.get(i), (MediaCodec.BufferInfo) ((ArrayList) c27Var.c).get(i), -j);
        }
    }
}
