package defpackage;

import android.graphics.Color;
public class em0 implements dm0 {
    public final nvb a;
    public final int b;
    public final float c;
    public int d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;

    public em0(nvb nvbVar, int i, float f) {
        this.n = -1;
        this.r = qwb.b;
        this.a = nvbVar;
        this.b = i;
        this.c = f;
        d();
    }

    @Override
    public int D0() {
        a();
        if (b() && Color.alpha(svb.w0(this.n, this.a)) != 0) {
            return 0;
        }
        return this.h;
    }

    @Override
    public int D1() {
        a();
        if (b()) {
            return svb.w0(svb.xa, this.a);
        }
        return this.e;
    }

    @Override
    public final float E0() {
        if (b()) {
            return ul.O(1.0f);
        }
        return -1.0f;
    }

    @Override
    public final float G0() {
        if (b()) {
            return ul.O(2.25f);
        }
        return -1.0f;
    }

    @Override
    public int U() {
        a();
        if (b() && Color.alpha(svb.w0(this.n, this.a)) != 0) {
            return 0;
        }
        return this.f;
    }

    public final void a() {
        if (this.r != qwb.b) {
            d();
        }
    }

    @Override
    public int a2() {
        a();
        return this.d;
    }

    public final boolean b() {
        if (this.n >= 0 && svb.i1(this.a)) {
            return true;
        }
        return false;
    }

    public boolean c() {
        if (ul.B(svb.w0(this.b, this.a)) < 0.721f) {
            return true;
        }
        return false;
    }

    public final void d() {
        this.r = qwb.b;
        this.d = svb.r1(this.c, svb.w0(this.b, this.a));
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
    public final float q1() {
        return ul.O(0.6f);
    }

    @Override
    public final int r1() {
        if (b()) {
            return svb.w0(svb.ya, this.a);
        }
        return 0;
    }

    @Override
    public final int s0() {
        if (b()) {
            return svb.w0(this.n, this.a);
        }
        return 0;
    }

    public em0(int i, nvb nvbVar) {
        this(nvbVar, i, wc6.e(262144) ? 0.85f : 0.76f);
    }
}
