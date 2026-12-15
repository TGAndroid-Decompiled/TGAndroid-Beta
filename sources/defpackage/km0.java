package defpackage;

import android.graphics.Color;
public class km0 implements jm0 {
    public final ayb a;
    public final int b;
    public final float c;
    public int d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;

    public km0(ayb aybVar, int i, float f) {
        this.n = -1;
        this.r = gzb.b;
        this.a = aybVar;
        this.b = i;
        this.c = f;
        d();
    }

    @Override
    public int A0() {
        a();
        if (b() && Color.alpha(eyb.u0(this.n, this.a)) != 0) {
            return 0;
        }
        return this.h;
    }

    @Override
    public final float J0() {
        if (b()) {
            return bm.O(1.0f);
        }
        return -1.0f;
    }

    @Override
    public final float K0() {
        if (b()) {
            return bm.O(2.25f);
        }
        return -1.0f;
    }

    @Override
    public int K1() {
        a();
        return this.d;
    }

    @Override
    public int M() {
        a();
        if (b() && Color.alpha(eyb.u0(this.n, this.a)) != 0) {
            return 0;
        }
        return this.f;
    }

    public final void a() {
        if (this.r != gzb.b) {
            d();
        }
    }

    public final boolean b() {
        if (this.n >= 0 && eyb.g1(this.a)) {
            return true;
        }
        return false;
    }

    public boolean c() {
        if (bm.B(eyb.u0(this.b, this.a)) < 0.721f) {
            return true;
        }
        return false;
    }

    @Override
    public final float c1() {
        return bm.O(0.6f);
    }

    public final void d() {
        this.r = gzb.b;
        this.d = eyb.p1(this.c, eyb.u0(this.b, this.a));
        if (c()) {
            this.f = 687865855;
            this.h = 352321535;
            this.e = 0;
            return;
        }
        this.f = -1;
        this.h = -1;
        this.e = 536870912;
    }

    @Override
    public final int g1() {
        if (b()) {
            return eyb.u0(eyb.sa, this.a);
        }
        return 0;
    }

    @Override
    public int h1() {
        a();
        if (b()) {
            return eyb.u0(eyb.ra, this.a);
        }
        return this.e;
    }

    @Override
    public final int j0() {
        if (b()) {
            return eyb.u0(this.n, this.a);
        }
        return 0;
    }

    public km0(int i, ayb aybVar) {
        this(aybVar, i, ze6.e(262144) ? 0.85f : 0.76f);
    }
}
