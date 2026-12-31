package defpackage;

import android.graphics.Color;
public class vm0 implements um0 {
    public final wue a;
    public final int b;
    public final float c;
    public int d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;

    public vm0(float f, int i, wue wueVar) {
        this.n = -1;
        this.r = bwe.b;
        this.a = wueVar;
        this.b = i;
        this.c = f;
        d();
    }

    @Override
    public int C0() {
        a();
        if (b() && Color.alpha(ave.u0(this.n, this.a)) != 0) {
            return 0;
        }
        return this.h;
    }

    @Override
    public final float D0() {
        if (b()) {
            return pm.O(1.0f);
        }
        return -1.0f;
    }

    @Override
    public final float H0() {
        if (b()) {
            return pm.O(2.25f);
        }
        return -1.0f;
    }

    public final void a() {
        if (this.r != bwe.b) {
            d();
        }
    }

    @Override
    public int a0() {
        a();
        if (b() && Color.alpha(ave.u0(this.n, this.a)) != 0) {
            return 0;
        }
        return this.f;
    }

    public final boolean b() {
        if (this.n >= 0 && ave.h1(this.a)) {
            return true;
        }
        return false;
    }

    public boolean c() {
        if (pm.B(ave.u0(this.b, this.a)) < 0.721f) {
            return true;
        }
        return false;
    }

    @Override
    public final float c1() {
        return pm.O(0.6f);
    }

    public final void d() {
        this.r = bwe.b;
        this.d = ave.q1(this.c, ave.u0(this.b, this.a));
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
    public int f1() {
        if (b()) {
            return ave.u0(ave.sa, this.a);
        }
        return 0;
    }

    @Override
    public int j() {
        a();
        return this.d;
    }

    @Override
    public int o1() {
        a();
        if (b()) {
            return ave.u0(ave.ra, this.a);
        }
        return this.e;
    }

    @Override
    public int y0() {
        if (b()) {
            return ave.u0(this.n, this.a);
        }
        return 0;
    }

    public vm0(int i, wue wueVar) {
        this(a3i.e(262144) ? 0.85f : 0.76f, i, wueVar);
    }
}
