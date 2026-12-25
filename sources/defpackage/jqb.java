package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
public final class jqb implements at3 {
    public final long H;
    public int I;
    public boolean J;
    public long K;
    public final hqb a;
    public float[] b;
    public int c;
    public final long d;
    public final long e;
    public final long f;
    public final long h;
    public final Long n;
    public final long[] r;
    public final long[] s;
    public final AtomicBoolean w;
    public long x;
    public final float[] y;

    public jqb(hqb hqbVar, float[] fArr, long j, long j2, long j3, Long l, long j4, long[] jArr, long[] jArr2, AtomicBoolean atomicBoolean) {
        float[] fArr2;
        this.K = Long.MAX_VALUE;
        this.a = hqbVar;
        this.b = fArr;
        this.d = j;
        this.e = j2;
        this.f = j3;
        this.n = l;
        this.h = j4;
        this.r = jArr;
        this.s = jArr2;
        this.w = atomicBoolean;
        this.H = j3 - 2000;
        if (l == null) {
            fArr2 = new float[64000];
        } else {
            fArr2 = null;
        }
        this.y = fArr2;
        if (l != null) {
            this.J = true;
            this.K = Math.max(0L, ((l.longValue() + 1500) - j) << 4);
        }
    }

    public final void a(boolean z) {
        int i;
        if (this.J) {
            return;
        }
        this.J = true;
        long j = this.d;
        long j2 = (this.x / 16) + j;
        long[] jArr = this.s;
        if (z && j2 < this.h - 1000) {
            jArr[0] = j2;
        }
        long j3 = jArr[0];
        long j4 = this.f;
        if (j3 > 2000 + j4) {
            Long l = this.n;
            if (l != null) {
                j3 = l.longValue();
            } else {
                float[] fArr = this.y;
                if (fArr != null && (i = this.I) > 0) {
                    j3 = (rqb.p(0, i, fArr) / 16) + this.H;
                } else {
                    j3 = j4;
                }
            }
        }
        long max = Math.max(this.e, Math.min(j2, j3));
        this.r[0] = max;
        this.K = Math.max(0L, ((max + 1500) - j) << 4);
    }

    public final void b(int i, int i2, float[] fArr) {
        float[] fArr2 = this.y;
        if (fArr2 != null && !this.J) {
            long j = this.x;
            long j2 = (this.H - this.d) << 4;
            long length = fArr2.length + j2;
            long max = Math.max(j, j2);
            long j3 = i2 + j;
            long min = Math.min(j3, length);
            if (min > max) {
                int i3 = i + ((int) (max - j));
                int i4 = (int) (max - j2);
                int i5 = (int) (min - max);
                System.arraycopy(fArr, i3, fArr2, i4, i5);
                this.I = Math.max(this.I, i4 + i5);
            }
            if (j3 >= length) {
                a(false);
            }
        }
    }

    @Override
    public final int c(int i, int i2, float[] fArr) {
        int i3;
        if (!this.w.get()) {
            long j = this.x;
            long j2 = this.K;
            if (j < j2) {
                int min = (int) Math.min(i2, j2 - j);
                float[] fArr2 = this.b;
                if (fArr2 != null && (i3 = this.c) < fArr2.length) {
                    int min2 = Math.min(min, fArr2.length - i3);
                    System.arraycopy(this.b, this.c, fArr, i, min2);
                    int i4 = this.c + min2;
                    this.c = i4;
                    if (i4 >= this.b.length) {
                        this.b = null;
                    }
                    b(i, min2, fArr);
                    this.x += min2;
                    return min2;
                }
                int c = this.a.c(i, min, fArr);
                if (c <= 0) {
                    a(true);
                    return 0;
                }
                b(i, c, fArr);
                long j3 = this.x + c;
                this.x = j3;
                long j4 = this.K;
                if (j3 > j4) {
                    this.x = j4;
                    return Math.max(0, c - ((int) (j3 - j4)));
                }
                return c;
            }
        }
        return 0;
    }

    @Override
    public final void close() {
        this.a.close();
    }
}
