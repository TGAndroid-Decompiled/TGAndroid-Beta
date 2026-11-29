package defpackage;

import android.graphics.Color;
public class cm0 implements bm0 {
    public final wqb a;
    public final int b;
    public final float c;
    public int d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;

    public cm0(wqb wqbVar, int i, float f) {
        this.n = -1;
        this.r = asb.b;
        this.a = wqbVar;
        this.b = i;
        this.c = f;
        d();
    }

    @Override
    public final float B0() {
        if (b()) {
            return hm.N(1.0f);
        }
        return -1.0f;
    }

    @Override
    public final float D0() {
        if (b()) {
            return hm.N(2.25f);
        }
        return -1.0f;
    }

    @Override
    public int Q1() {
        a();
        return this.d;
    }

    @Override
    public int X() {
        a();
        if (b() && Color.alpha(brb.v0(this.n, this.a)) != 0) {
            return 0;
        }
        return this.f;
    }

    public final void a() {
        if (this.r != asb.b) {
            d();
        }
    }

    public final boolean b() {
        if (this.n >= 0 && brb.g1(this.a)) {
            return true;
        }
        return false;
    }

    public boolean c() {
        if (hm.B(brb.v0(this.b, this.a)) < 0.721f) {
            return true;
        }
        return false;
    }

    public final void d() {
        this.r = asb.b;
        this.d = brb.p1(this.c, brb.v0(this.b, this.a));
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
    public final float m1() {
        return hm.N(0.6f);
    }

    @Override
    public final int p0() {
        if (b()) {
            return brb.v0(this.n, this.a);
        }
        return 0;
    }

    @Override
    public final int p1() {
        if (b()) {
            return brb.v0(brb.ya, this.a);
        }
        return 0;
    }

    @Override
    public int x0() {
        a();
        if (b() && Color.alpha(brb.v0(this.n, this.a)) != 0) {
            return 0;
        }
        return this.h;
    }

    @Override
    public int x1() {
        a();
        if (b()) {
            return brb.v0(brb.xa, this.a);
        }
        return this.e;
    }

    public cm0(int i, wqb wqbVar) {
        this(wqbVar, i, ga6.e(262144) ? 0.85f : 0.76f);
    }
}
