package defpackage;

import android.graphics.Color;
public class am0 implements zl0 {
    public final stb a;
    public final int b;
    public final float c;
    public int d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;

    public am0(stb stbVar, int i, float f) {
        this.n = -1;
        this.r = uub.b;
        this.a = stbVar;
        this.b = i;
        this.c = f;
        d();
    }

    @Override
    public final float B0() {
        if (b()) {
            return pl.O(2.25f);
        }
        return -1.0f;
    }

    @Override
    public int Q1() {
        a();
        return this.d;
    }

    @Override
    public int V() {
        a();
        if (b() && Color.alpha(wtb.v0(this.n, this.a)) != 0) {
            return 0;
        }
        return this.f;
    }

    public final void a() {
        if (this.r != uub.b) {
            d();
        }
    }

    public final boolean b() {
        if (this.n >= 0 && wtb.g1(this.a)) {
            return true;
        }
        return false;
    }

    public boolean c() {
        if (pl.B(wtb.v0(this.b, this.a)) < 0.721f) {
            return true;
        }
        return false;
    }

    public final void d() {
        this.r = uub.b;
        this.d = wtb.p1(this.c, wtb.v0(this.b, this.a));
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
    public final int m0() {
        if (b()) {
            return wtb.v0(this.n, this.a);
        }
        return 0;
    }

    @Override
    public final float m1() {
        return pl.O(0.6f);
    }

    @Override
    public final int p1() {
        if (b()) {
            return wtb.v0(wtb.ya, this.a);
        }
        return 0;
    }

    @Override
    public int v0() {
        a();
        if (b() && Color.alpha(wtb.v0(this.n, this.a)) != 0) {
            return 0;
        }
        return this.h;
    }

    @Override
    public final float x0() {
        if (b()) {
            return pl.O(1.0f);
        }
        return -1.0f;
    }

    @Override
    public int x1() {
        a();
        if (b()) {
            return wtb.v0(wtb.xa, this.a);
        }
        return this.e;
    }

    public am0(int i, stb stbVar) {
        this(stbVar, i, hc6.e(262144) ? 0.85f : 0.76f);
    }
}
