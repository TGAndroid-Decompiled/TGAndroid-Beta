package defpackage;
public final class rbf {
    public float a;
    public float b;
    public long c;
    public long d;
    public short e;
    public h63 f;

    public final boolean a(long j) {
        long j2 = this.e;
        if (j2 > 0 && j - this.c < this.d + j2) {
            return true;
        }
        return false;
    }

    public final void b(float f) {
        this.b = f;
        this.a = f;
        this.e = (short) 0;
    }

    public final void c(long j, float f, long j2, long j3, h63 h63Var) {
        this.a = d(j);
        this.b = f;
        this.c = j;
        this.d = j2;
        this.e = (int) j3;
        this.f = h63Var;
    }

    public final float d(long j) {
        long j2 = this.e;
        if (j2 <= 0) {
            return this.b;
        }
        long j3 = (j - this.c) - this.d;
        if (j3 <= 0) {
            return this.a;
        }
        if (j3 >= j2) {
            this.e = (short) 0;
            return this.b;
        }
        float f = this.a;
        return (this.f.getInterpolation(((float) j3) / ((float) j2)) * (this.b - f)) + f;
    }
}
