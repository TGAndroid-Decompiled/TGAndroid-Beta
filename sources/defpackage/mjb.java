package defpackage;

import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import java.io.Closeable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
public final class mjb implements kp3 {
    public boolean E;
    public boolean F;
    public boolean G;
    public float[] H;
    public int I;
    public int J;
    public final MediaExtractor a;
    public final MediaCodec b;
    public final Closeable c;
    public final wjb d;
    public final AtomicBoolean e;
    public final long f;
    public final long h;
    public final MediaCodec.BufferInfo n;
    public int r;
    public int s;
    public long w;
    public final long x;
    public double y;

    public mjb(defpackage.ujb r14, long r15, long r17, defpackage.wjb r19, java.util.concurrent.atomic.AtomicBoolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mjb.<init>(ujb, long, long, wjb, java.util.concurrent.atomic.AtomicBoolean):void");
    }

    @Override
    public final int c(int i, int i2, float[] fArr) {
        MediaCodec mediaCodec;
        int i3;
        int i4;
        int i5;
        int i6;
        double d;
        double d2;
        int dequeueInputBuffer;
        int i7 = 0;
        if (this.G || (mediaCodec = this.b) == null || i2 <= 0) {
            return 0;
        }
        int i8 = this.I;
        int i9 = this.J;
        if (i8 < i9) {
            i3 = Math.min(i2, i9 - i8);
            System.arraycopy(this.H, this.I, fArr, i, i3);
            int i10 = this.I + i3;
            this.I = i10;
            if (i10 >= this.J) {
                this.J = 0;
                this.I = 0;
            }
        } else {
            i3 = 0;
        }
        while (i3 < i2 && !this.F) {
            AtomicBoolean atomicBoolean = this.e;
            if (atomicBoolean != null && atomicBoolean.get()) {
                break;
            }
            boolean z = true;
            if (!this.E && (dequeueInputBuffer = mediaCodec.dequeueInputBuffer(5000L)) >= 0) {
                ByteBuffer inputBuffer = mediaCodec.getInputBuffer(dequeueInputBuffer);
                MediaExtractor mediaExtractor = this.a;
                int readSampleData = mediaExtractor.readSampleData(inputBuffer, i7);
                if (readSampleData >= 0) {
                    i4 = i3;
                    long j = this.h;
                    if (j == Long.MAX_VALUE || mediaExtractor.getSampleTime() <= j) {
                        this.b.queueInputBuffer(dequeueInputBuffer, 0, readSampleData, mediaExtractor.getSampleTime(), 0);
                        mediaExtractor.advance();
                    }
                } else {
                    i4 = i3;
                }
                this.b.queueInputBuffer(dequeueInputBuffer, 0, 0, 0L, 4);
                this.E = true;
            } else {
                i4 = i3;
            }
            MediaCodec.BufferInfo bufferInfo = this.n;
            int dequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, 5000L);
            if (dequeueOutputBuffer == -2) {
                MediaFormat outputFormat = mediaCodec.getOutputFormat();
                if (outputFormat.containsKey("sample-rate")) {
                    this.r = outputFormat.getInteger("sample-rate");
                }
                if (outputFormat.containsKey("channel-count")) {
                    this.s = outputFormat.getInteger("channel-count");
                }
            } else if (dequeueOutputBuffer >= 0) {
                if ((bufferInfo.flags & 4) != 0) {
                    this.F = true;
                }
                if (bufferInfo.size > 0) {
                    long j2 = bufferInfo.presentationTimeUs;
                    if (100000 + j2 >= this.f) {
                        if (this.w < 0) {
                            this.w = j2;
                        }
                        ByteBuffer outputBuffer = mediaCodec.getOutputBuffer(dequeueOutputBuffer);
                        outputBuffer.position(bufferInfo.offset);
                        outputBuffer.limit(bufferInfo.offset + bufferInfo.size);
                        ShortBuffer asShortBuffer = outputBuffer.order(ByteOrder.LITTLE_ENDIAN).asShortBuffer();
                        int max = Math.max(1, this.s);
                        int remaining = asShortBuffer.remaining() / max;
                        double d3 = this.r / 16000.0d;
                        i5 = i4;
                        while (true) {
                            d = this.y;
                            boolean z2 = z;
                            double d4 = d3;
                            d2 = remaining;
                            if (d >= d2) {
                                break;
                            }
                            int i11 = (int) d;
                            int max2 = Math.max(i11 + 1, Math.min(remaining, (int) (d + d4)));
                            int i12 = 0;
                            for (int i13 = i11; i13 < max2; i13++) {
                                for (int i14 = 0; i14 < max; i14++) {
                                    i12 += asShortBuffer.get((i13 * max) + i14);
                                }
                            }
                            float f = (i12 / ((max2 - i11) * max)) / 32768.0f;
                            if (i5 < i2) {
                                fArr[i + i5] = f;
                                i5++;
                            } else {
                                int i15 = this.J;
                                float[] fArr2 = this.H;
                                if (i15 == fArr2.length) {
                                    fArr2 = Arrays.copyOf(fArr2, Math.max(2048, fArr2.length << 1));
                                    this.H = fArr2;
                                }
                                int i16 = this.J;
                                this.J = i16 + 1;
                                fArr2[i16] = f;
                            }
                            this.y += d4;
                            z = z2;
                            d3 = d4;
                        }
                        this.y = d - d2;
                        i6 = 0;
                        mediaCodec.releaseOutputBuffer(dequeueOutputBuffer, false);
                        i3 = i5;
                        i7 = i6;
                    }
                }
                i5 = i4;
                i6 = 0;
                mediaCodec.releaseOutputBuffer(dequeueOutputBuffer, false);
                i3 = i5;
                i7 = i6;
            }
            i6 = 0;
            i3 = i4;
            i7 = i6;
        }
        return i3;
    }

    @Override
    public final synchronized void close() {
        if (this.G) {
            return;
        }
        this.G = true;
        try {
            MediaCodec mediaCodec = this.b;
            if (mediaCodec != null) {
                mediaCodec.stop();
                this.b.release();
            }
        } catch (Throwable unused) {
        }
        try {
            this.a.release();
        } catch (Throwable unused2) {
        }
        Closeable closeable = this.c;
        if (closeable != null) {
            wjb wjbVar = this.d;
            if (wjbVar != null) {
                wjbVar.a.remove(closeable);
            }
            try {
                this.c.close();
            } catch (Throwable unused3) {
            }
        }
    }
}
