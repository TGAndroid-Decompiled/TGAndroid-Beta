package defpackage;

import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.util.ArrayList;
public abstract class ckf {
    public static le3 a(File file, k4a k4aVar, long j, long j2, boolean z, y4a y4aVar) {
        MediaFormat mediaFormat;
        long j3;
        long j4;
        long j5;
        int i;
        ?? r9;
        String str;
        MediaFormat mediaFormat2;
        boolean z2;
        k4a k4aVar2 = k4aVar;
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
                byte b = y4aVar.c;
                synchronized (k4aVar) {
                    k4aVar2.u = b;
                }
                if (mediaFormat != null) {
                    k4aVar2.n(mediaFormat, false);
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
                            k4aVar2.n(trackFormat, true);
                            b(file, k4aVar2, max, max, max2);
                            str = "copy";
                            j5 = 0;
                            r9 = 0;
                            i = 2;
                            j4 = max;
                        } else {
                            long min = Math.min(j8, max2);
                            e29 e29Var = new e29();
                            dkf.c(file, j7, max, min, y4aVar.a, y4aVar.b, y4aVar.c, e29Var);
                            j4 = max;
                            if (((MediaFormat) e29Var.d) != null && !((ArrayList) e29Var.b).isEmpty()) {
                                j5 = 0;
                                boolean m = k4a.m(trackFormat, (MediaFormat) e29Var.d, "csd-0", "csd-1");
                                if (min >= max2) {
                                    if (m) {
                                        mediaFormat2 = trackFormat;
                                    } else {
                                        mediaFormat2 = (MediaFormat) e29Var.d;
                                    }
                                    k4aVar2.n(mediaFormat2, true);
                                    e(k4aVar2, e29Var, j4);
                                    str = "reencode-range-in-gop";
                                    i = 2;
                                    r9 = 0;
                                } else if (m) {
                                    k4aVar2.n(trackFormat, true);
                                    e(k4aVar2, e29Var, j4);
                                    i = 2;
                                    r9 = 0;
                                    b(file, k4aVar2, j8, j4, max2);
                                    str = "reencode-head";
                                } else {
                                    i = 2;
                                    r9 = 0;
                                    dkf.c(file, j7, j4, max2, y4aVar.a, y4aVar.b, y4aVar.c, new mk2(k4aVar2, j4, (byte) 7));
                                    j4 = j4;
                                    str = "reencode-all";
                                }
                            } else {
                                nn6.o("Re-encoded trim start produced no frames");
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
                                        k4aVar2.q(false, byteBuffer, bufferInfo, -j4);
                                        mediaExtractor.advance();
                                        allocateDirect = byteBuffer;
                                        k4aVar2 = k4aVar;
                                    }
                                } else {
                                    throw new IOException("Source track disappeared");
                                }
                            } finally {
                            }
                        }
                        return new le3(j4 / 1000, k4aVar.h(), str);
                    }
                    nn6.o("Trim range has no video sync sample");
                    return null;
                } finally {
                }
            }
            throw new IOException("Source file has no required tracks");
        } finally {
        }
    }

    public static void b(File file, k4a k4aVar, long j, long j2, long j3) {
        ByteBuffer byteBuffer;
        MediaCodec.BufferInfo bufferInfo;
        k4a k4aVar2;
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
                        k4aVar2 = k4aVar;
                        k4aVar2.q(true, byteBuffer, bufferInfo, -j2);
                    } else {
                        byteBuffer = allocateDirect;
                        bufferInfo = bufferInfo2;
                        k4aVar2 = k4aVar;
                    }
                    mediaExtractor.advance();
                    k4aVar = k4aVar2;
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

    public static void e(k4a k4aVar, e29 e29Var, long j) {
        ArrayList arrayList = (ArrayList) e29Var.b;
        for (int i = 0; i < arrayList.size(); i++) {
            k4aVar.q(true, (ByteBuffer) arrayList.get(i), (MediaCodec.BufferInfo) ((ArrayList) e29Var.c).get(i), -j);
        }
    }
}
