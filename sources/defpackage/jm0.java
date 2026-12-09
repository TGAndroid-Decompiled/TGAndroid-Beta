package defpackage;

import android.graphics.Color;
public class jm0 implements im0 {
    public final iwb a;
    public final int b;
    public final float c;
    public int d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;

    public jm0(iwb iwbVar, int i, float f) {
        this.n = -1;
        this.r = lxb.b;
        this.a = iwbVar;
        this.b = i;
        this.c = f;
        d();
    }

    @Override
    public int C0() {
        a();
        if (b() && Color.alpha(nwb.w0(this.n, this.a)) != 0) {
            return 0;
        }
        return this.h;
    }

    @Override
    public int E1() {
        a();
        if (b()) {
            return nwb.w0(nwb.xa, this.a);
        }
        return this.e;
    }

    @Override
    public final float G0() {
        if (b()) {
            return bm.O(1.0f);
        }
        return -1.0f;
    }

    @Override
    public final float I0() {
        if (b()) {
            return bm.O(2.25f);
        }
        return -1.0f;
    }

    @Override
    public int U() {
        a();
        if (b() && Color.alpha(nwb.w0(this.n, this.a)) != 0) {
            return 0;
        }
        return this.f;
    }

    @Override
    public int Z1() {
        a();
        return this.d;
    }

    public final void a() {
        if (this.r != lxb.b) {
            d();
        }
    }

    public final boolean b() {
        if (this.n >= 0 && nwb.i1(this.a)) {
            return true;
        }
        return false;
    }

    public boolean c() {
        if (bm.B(nwb.w0(this.b, this.a)) < 0.721f) {
            return true;
        }
        return false;
    }

    public final void d() {
        this.r = lxb.b;
        this.d = nwb.r1(this.c, nwb.w0(this.b, this.a));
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
    public final int p0() {
        if (b()) {
            return nwb.w0(this.n, this.a);
        }
        return 0;
    }

    @Override
    public final float q1() {
        return bm.O(0.6f);
    }

    @Override
    public final int r1() {
        if (b()) {
            return nwb.w0(nwb.ya, this.a);
        }
        return 0;
    }

    public jm0(int i, iwb iwbVar) {
        this(iwbVar, i, be6.e(262144) ? 0.85f : 0.76f);
    }
}
