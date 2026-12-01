package defpackage;

import android.graphics.Color;
public class nl0 implements ml0 {
    public final vsb a;
    public final int b;
    public final float c;
    public int d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;

    public nl0(vsb vsbVar, int i, float f) {
        this.n = -1;
        this.r = xtb.b;
        this.a = vsbVar;
        this.b = i;
        this.c = f;
        d();
    }

    @Override
    public int K1() {
        a();
        return this.d;
    }

    @Override
    public int V() {
        a();
        if (b() && Color.alpha(zsb.v0(this.n, this.a)) != 0) {
            return 0;
        }
        return this.f;
    }

    public final void a() {
        if (this.r != xtb.b) {
            d();
        }
    }

    public final boolean b() {
        if (this.n >= 0 && zsb.g1(this.a)) {
            return true;
        }
        return false;
    }

    public boolean c() {
        if (gl.B(zsb.v0(this.b, this.a)) < 0.721f) {
            return true;
        }
        return false;
    }

    public final void d() {
        this.r = xtb.b;
        this.d = zsb.p1(this.c, zsb.v0(this.b, this.a));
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
    public final int g0() {
        if (b()) {
            return zsb.v0(this.n, this.a);
        }
        return 0;
    }

    @Override
    public final float g1() {
        return gl.O(0.6f);
    }

    @Override
    public final int h1() {
        if (b()) {
            return zsb.v0(zsb.ya, this.a);
        }
        return 0;
    }

    @Override
    public int r1() {
        a();
        if (b()) {
            return zsb.v0(zsb.xa, this.a);
        }
        return this.e;
    }

    @Override
    public int u0() {
        a();
        if (b() && Color.alpha(zsb.v0(this.n, this.a)) != 0) {
            return 0;
        }
        return this.h;
    }

    @Override
    public final float w0() {
        if (b()) {
            return gl.O(1.0f);
        }
        return -1.0f;
    }

    @Override
    public final float y0() {
        if (b()) {
            return gl.O(2.25f);
        }
        return -1.0f;
    }

    public nl0(int i, vsb vsbVar) {
        this(vsbVar, i, mb6.e(262144) ? 0.85f : 0.76f);
    }
}
