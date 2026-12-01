package defpackage;

import android.graphics.Color;
public final class bm0 extends zl0 {
    public final vsb s;

    public bm0(vsb vsbVar, vsb vsbVar2) {
        super(vsbVar);
        this.s = vsbVar2;
    }

    @Override
    public final int V() {
        int a = a(this.c);
        vsb vsbVar = this.s;
        if (zsb.g1(vsbVar) && Color.alpha(zsb.v0(zsb.wa, vsbVar)) != 0) {
            return 0;
        }
        return a;
    }

    @Override
    public final float b() {
        if (zsb.g1(this.s)) {
            return gl.O(1.0f);
        }
        return this.r;
    }

    @Override
    public final float c() {
        if (zsb.g1(this.s)) {
            return gl.O(2.25f);
        }
        return this.n;
    }

    @Override
    public final int g0() {
        vsb vsbVar = this.s;
        if (zsb.g1(vsbVar)) {
            return zsb.v0(zsb.wa, vsbVar);
        }
        return 0;
    }

    @Override
    public final float g1() {
        return gl.O(0.6f);
    }

    @Override
    public final int h1() {
        vsb vsbVar = this.s;
        if (zsb.g1(vsbVar)) {
            return zsb.v0(zsb.ya, vsbVar);
        }
        return 0;
    }

    @Override
    public final int r1() {
        vsb vsbVar = this.s;
        if (zsb.g1(vsbVar)) {
            return zsb.v0(zsb.xa, vsbVar);
        }
        return a(this.b);
    }

    @Override
    public final int u0() {
        int a = a(this.d);
        vsb vsbVar = this.s;
        if (zsb.g1(vsbVar) && Color.alpha(zsb.v0(zsb.wa, vsbVar)) != 0) {
            return 0;
        }
        return a;
    }
}
