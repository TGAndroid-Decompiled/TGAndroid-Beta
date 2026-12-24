package defpackage;

import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.util.ArrayList;
public abstract class qcf {
    public static mz9 a(File file, xy9 xy9Var, long j, long j2, boolean z, lz9 lz9Var) {
        MediaFormat mediaFormat;
        long j3;
        long j4;
        long j5;
        int i;
        ?? r9;
        String str;
        MediaFormat mediaFormat2;
        boolean z2;
        xy9 xy9Var2 = xy9Var;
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
                int i2 = lz9Var.c;
                synchronized (xy9Var) {
                    xy9Var2.t = i2;
                }
                if (mediaFormat != null) {
                    xy9Var2.n(mediaFormat, false);
                }
                mediaExtractor = new MediaExtractor();
                try {
                    mediaExtractor.setDataSource(file.getAbsolutePath());
                    int d3 = d(mediaExtractor, true);
                    long j6 = Long.MAX_VALUE;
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
                                    j6 = sampleTime;
                                    break;
                                }
                            }
                            mediaExtractor.advance();
                        }
                    } else {
                        j3 = Long.MIN_VALUE;
                    }
                    mediaExtractor.release();
                    long[] jArr = {j3, j6};
                    long j7 = jArr[0];
                    long j8 = jArr[1];
                    if (j7 != Long.MIN_VALUE) {
                        if (j7 == max) {
                            xy9Var2.n(trackFormat, true);
                            b(file, xy9Var2, max, max, max2);
                            str = "copy";
                            j5 = 0;
                            r9 = 0;
                            i = 2;
                            j4 = max;
                        } else {
                            long min = Math.min(j8, max2);
                            on9 on9Var = new on9();
                            rcf.c(file, j7, max, min, lz9Var.a, lz9Var.b, lz9Var.c, on9Var);
                            j4 = max;
                            if (((MediaFormat) on9Var.d) != null && !((ArrayList) on9Var.b).isEmpty()) {
                                j5 = 0;
                                boolean m = xy9.m(trackFormat, (MediaFormat) on9Var.d, "csd-0", "csd-1");
                                if (min >= max2) {
                                    if (m) {
                                        mediaFormat2 = trackFormat;
                                    } else {
                                        mediaFormat2 = (MediaFormat) on9Var.d;
                                    }
                                    xy9Var2.n(mediaFormat2, true);
                                    e(xy9Var2, on9Var, j4);
                                    str = "reencode-range-in-gop";
                                    i = 2;
                                    r9 = 0;
                                } else if (m) {
                                    xy9Var2.n(trackFormat, true);
                                    e(xy9Var2, on9Var, j4);
                                    i = 2;
                                    r9 = 0;
                                    b(file, xy9Var2, j8, j4, max2);
                                    str = "reencode-head";
                                } else {
                                    i = 2;
                                    r9 = 0;
                                    rcf.c(file, j7, j4, max2, lz9Var.a, lz9Var.b, lz9Var.c, new jj2(xy9Var2, j4, (byte) 7));
                                    j4 = j4;
                                    str = "reencode-all";
                                }
                            } else {
                                vi6.l("Re-encoded trim start produced no frames");
                                return null;
                            }
                        }
                        if (z) {
                            mediaExtractor = new MediaExtractor();
                            MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
                            ByteBuffer allocateDirect = ByteBuffer.allocateDirect(2097152);
                            try {
                                mediaExtractor.setDataSource(file.getAbsolutePath());
                                int d4 = d(mediaExtractor, r9);
                                if (d4 >= 0) {
                                    mediaExtractor.selectTrack(d4);
                                    mediaExtractor.seekTo(j4, i);
                                    while (mediaExtractor.getSampleTime() >= j5 && mediaExtractor.getSampleTime() < j4) {
                                        mediaExtractor.advance();
                                    }
                                    while (mediaExtractor.getSampleTime() >= j5 && mediaExtractor.getSampleTime() < max2) {
                                        allocateDirect.clear();
                                        int readSampleData = mediaExtractor.readSampleData(allocateDirect, r9);
                                        if (readSampleData < 0) {
                                            break;
                                        }
                                        bufferInfo.set(0, readSampleData, mediaExtractor.getSampleTime(), mediaExtractor.getSampleFlags());
                                        ByteBuffer byteBuffer = allocateDirect;
                                        xy9Var2.q(false, byteBuffer, bufferInfo, -j4);
                                        mediaExtractor.advance();
                                        allocateDirect = byteBuffer;
                                        xy9Var2 = xy9Var;
                                    }
                                } else {
                                    throw new IOException("Source track disappeared");
                                }
                            } finally {
                            }
                        }
                        return new mz9(j4 / 1000, xy9Var.h(), str);
                    }
                    vi6.l("Trim range has no video sync sample");
                    return null;
                } finally {
                }
            }
            throw new IOException("Source file has no required tracks");
        } finally {
        }
    }

    public static void b(File file, xy9 xy9Var, long j, long j2, long j3) {
        ByteBuffer byteBuffer;
        MediaCodec.BufferInfo bufferInfo;
        xy9 xy9Var2;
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
                        xy9Var2 = xy9Var;
                        xy9Var2.q(true, byteBuffer, bufferInfo, -j2);
                    } else {
                        byteBuffer = allocateDirect;
                        bufferInfo = bufferInfo2;
                        xy9Var2 = xy9Var;
                    }
                    mediaExtractor.advance();
                    xy9Var = xy9Var2;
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

    public static void e(xy9 xy9Var, on9 on9Var, long j) {
        ArrayList arrayList = (ArrayList) on9Var.b;
        for (int i = 0; i < arrayList.size(); i++) {
            xy9Var.q(true, (ByteBuffer) arrayList.get(i), (MediaCodec.BufferInfo) ((ArrayList) on9Var.c).get(i), -j);
        }
    }
}
