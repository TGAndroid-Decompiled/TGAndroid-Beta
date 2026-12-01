package defpackage;

import android.graphics.Color;
public final class bm0 extends zl0 {
    public final atb s;

    public bm0(atb atbVar, atb atbVar2) {
        super(atbVar);
        this.s = atbVar2;
    }

    @Override
    public final int V() {
        int a = a(this.c);
        atb atbVar = this.s;
        if (etb.g1(atbVar) && Color.alpha(etb.v0(etb.wa, atbVar)) != 0) {
            return 0;
        }
        return a;
    }

    @Override
    public final float b() {
        if (etb.g1(this.s)) {
            return gl.O(1.0f);
        }
        return this.r;
    }

    @Override
    public final float c() {
        if (etb.g1(this.s)) {
            return gl.O(2.25f);
        }
        return this.n;
    }

    @Override
    public final int g0() {
        atb atbVar = this.s;
        if (etb.g1(atbVar)) {
            return etb.v0(etb.wa, atbVar);
        }
        return 0;
    }

    @Override
    public final float g1() {
        return gl.O(0.6f);
    }

    @Override
    public final int h1() {
        atb atbVar = this.s;
        if (etb.g1(atbVar)) {
            return etb.v0(etb.ya, atbVar);
        }
        return 0;
    }

    @Override
    public final int r1() {
        atb atbVar = this.s;
        if (etb.g1(atbVar)) {
            return etb.v0(etb.xa, atbVar);
        }
        return a(this.b);
    }

    @Override
    public final int u0() {
        int a = a(this.d);
        atb atbVar = this.s;
        if (etb.g1(atbVar) && Color.alpha(etb.v0(etb.wa, atbVar)) != 0) {
            return 0;
        }
        return a;
    }
}
