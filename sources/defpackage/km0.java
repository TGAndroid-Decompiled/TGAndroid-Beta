package defpackage;

import android.graphics.Color;
public class km0 implements jm0 {
    public final rxb a;
    public final int b;
    public final float c;
    public int d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;

    public km0(rxb rxbVar, int i, float f) {
        this.n = -1;
        this.r = xyb.b;
        this.a = rxbVar;
        this.b = i;
        this.c = f;
        d();
    }

    @Override
    public int A0() {
        a();
        if (b() && Color.alpha(vxb.u0(this.n, this.a)) != 0) {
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
        if (b() && Color.alpha(vxb.u0(this.n, this.a)) != 0) {
            return 0;
        }
        return this.f;
    }

    public final void a() {
        if (this.r != xyb.b) {
            d();
        }
    }

    public final boolean b() {
        if (this.n >= 0 && vxb.g1(this.a)) {
            return true;
        }
        return false;
    }

    public boolean c() {
        if (bm.B(vxb.u0(this.b, this.a)) < 0.721f) {
            return true;
        }
        return false;
    }

    @Override
    public final float c1() {
        return bm.O(0.6f);
    }

    public final void d() {
        this.r = xyb.b;
        this.d = vxb.p1(this.c, vxb.u0(this.b, this.a));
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
            return vxb.u0(vxb.sa, this.a);
        }
        return 0;
    }

    @Override
    public int h1() {
        a();
        if (b()) {
            return vxb.u0(vxb.ra, this.a);
        }
        return this.e;
    }

    @Override
    public final int j0() {
        if (b()) {
            return vxb.u0(this.n, this.a);
        }
        return 0;
    }

    public km0(int i, rxb rxbVar) {
        this(rxbVar, i, we6.e(262144) ? 0.85f : 0.76f);
    }
}
