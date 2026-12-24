package defpackage;
public final class jy2 {
    public final float a;
    public final double b;
    public final int c;
    public final long d;
    public int e;

    public jy2(float f, int i, long j) {
        boolean z;
        boolean z2;
        if (j > 0) {
            z = true;
        } else {
            z = false;
        }
        alf.f(z);
        if (f > 0.0f) {
            z2 = true;
        } else {
            z2 = false;
        }
        alf.f(z2);
        alf.f(0 < j);
        this.d = j;
        this.a = f;
        this.c = Math.max(Math.round((((float) j) / 1000000.0f) * f), 1);
        this.b = 1000000.0f / f;
    }

    public final jy2 a() {
        return new jy2(this.a, 0, this.d);
    }

    public final boolean b() {
        if (this.e < this.c) {
            return true;
        }
        return false;
    }
}
