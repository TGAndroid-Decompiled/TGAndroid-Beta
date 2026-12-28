package defpackage;

import android.graphics.Color;
public class bn0 implements an0 {
    public final wie a;
    public final int b;
    public final float c;
    public int d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;

    public bn0(float f, int i, wie wieVar) {
        this.n = -1;
        this.r = cke.b;
        this.a = wieVar;
        this.b = i;
        this.c = f;
        d();
    }

    @Override
    public int D0() {
        if (b()) {
            return aje.u0(this.n, this.a);
        }
        return 0;
    }

    @Override
    public int M1() {
        a();
        if (b()) {
            return aje.u0(aje.ra, this.a);
        }
        return this.e;
    }

    @Override
    public int O0() {
        a();
        if (b() && Color.alpha(aje.u0(this.n, this.a)) != 0) {
            return 0;
        }
        return this.h;
    }

    @Override
    public final float Q0() {
        if (b()) {
            return nm.O(1.0f);
        }
        return -1.0f;
    }

    @Override
    public final float R0() {
        if (b()) {
            return nm.O(2.25f);
        }
        return -1.0f;
    }

    public final void a() {
        if (this.r != cke.b) {
            d();
        }
    }

    public final boolean b() {
        if (this.n >= 0 && aje.h1(this.a)) {
            return true;
        }
        return false;
    }

    public boolean c() {
        if (nm.B(aje.u0(this.b, this.a)) < 0.721f) {
            return true;
        }
        return false;
    }

    public final void d() {
        this.r = cke.b;
        this.d = aje.q1(this.c, aje.u0(this.b, this.a));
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
    public int l() {
        a();
        return this.d;
    }

    @Override
    public int l0() {
        a();
        if (b() && Color.alpha(aje.u0(this.n, this.a)) != 0) {
            return 0;
        }
        return this.f;
    }

    @Override
    public final float u1() {
        return nm.O(0.6f);
    }

    @Override
    public int v1() {
        if (b()) {
            return aje.u0(aje.sa, this.a);
        }
        return 0;
    }

    public bn0(int i, wie wieVar) {
        this(crh.e(262144) ? 0.85f : 0.76f, i, wieVar);
    }
}
