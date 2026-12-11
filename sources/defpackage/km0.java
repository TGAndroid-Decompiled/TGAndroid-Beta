package defpackage;

import android.graphics.Color;
public class km0 implements jm0 {
    public final ewb a;
    public final int b;
    public final float c;
    public int d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;

    public km0(ewb ewbVar, int i, float f) {
        this.n = -1;
        this.r = hxb.b;
        this.a = ewbVar;
        this.b = i;
        this.c = f;
        d();
    }

    @Override
    public int F0() {
        a();
        if (b() && Color.alpha(jwb.w0(this.n, this.a)) != 0) {
            return 0;
        }
        return this.h;
    }

    @Override
    public int F1() {
        a();
        if (b()) {
            return jwb.w0(jwb.xa, this.a);
        }
        return this.e;
    }

    @Override
    public final float H0() {
        if (b()) {
            return am.O(1.0f);
        }
        return -1.0f;
    }

    @Override
    public final float J0() {
        if (b()) {
            return am.O(2.25f);
        }
        return -1.0f;
    }

    @Override
    public int U() {
        a();
        if (b() && Color.alpha(jwb.w0(this.n, this.a)) != 0) {
            return 0;
        }
        return this.f;
    }

    public final void a() {
        if (this.r != hxb.b) {
            d();
        }
    }

    public final boolean b() {
        if (this.n >= 0 && jwb.i1(this.a)) {
            return true;
        }
        return false;
    }

    @Override
    public int b2() {
        a();
        return this.d;
    }

    public boolean c() {
        if (am.B(jwb.w0(this.b, this.a)) < 0.721f) {
            return true;
        }
        return false;
    }

    public final void d() {
        this.r = hxb.b;
        this.d = jwb.r1(this.c, jwb.w0(this.b, this.a));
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
    public final float r1() {
        return am.O(0.6f);
    }

    @Override
    public final int s1() {
        if (b()) {
            return jwb.w0(jwb.ya, this.a);
        }
        return 0;
    }

    @Override
    public final int t0() {
        if (b()) {
            return jwb.w0(this.n, this.a);
        }
        return 0;
    }

    public km0(int i, ewb ewbVar) {
        this(ewbVar, i, ae6.e(262144) ? 0.85f : 0.76f);
    }
}
