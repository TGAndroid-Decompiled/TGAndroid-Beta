package defpackage;
public final class hy2 {
    public final float a;
    public final double b;
    public final int c;
    public final long d;
    public int e;

    public hy2(float f, int i, long j) {
        boolean z;
        boolean z2;
        if (j > 0) {
            z = true;
        } else {
            z = false;
        }
        tjf.f(z);
        if (f > 0.0f) {
            z2 = true;
        } else {
            z2 = false;
        }
        tjf.f(z2);
        tjf.f(0 < j);
        this.d = j;
        this.a = f;
        this.c = Math.max(Math.round((((float) j) / 1000000.0f) * f), 1);
        this.b = 1000000.0f / f;
    }

    public final hy2 a() {
        return new hy2(this.a, 0, this.d);
    }

    public final boolean b() {
        if (this.e < this.c) {
            return true;
        }
        return false;
    }
}
