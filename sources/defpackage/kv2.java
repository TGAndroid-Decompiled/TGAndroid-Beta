package defpackage;
public final class kv2 {
    public final float a;
    public final double b;
    public final int c;
    public final long d;
    public int e;

    public kv2(float f, int i, long j) {
        boolean z;
        boolean z2;
        if (j > 0) {
            z = true;
        } else {
            z = false;
        }
        wyh.f(z);
        if (f > 0.0f) {
            z2 = true;
        } else {
            z2 = false;
        }
        wyh.f(z2);
        wyh.f(0 < j);
        this.d = j;
        this.a = f;
        this.c = Math.max(Math.round((((float) j) / 1000000.0f) * f), 1);
        this.b = 1000000.0f / f;
    }

    public final kv2 a() {
        return new kv2(this.a, 0, this.d);
    }

    public final boolean b() {
        if (this.e < this.c) {
            return true;
        }
        return false;
    }
}
