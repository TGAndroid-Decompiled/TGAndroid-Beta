package defpackage;

import android.graphics.Color;
public final class bm0 extends zl0 {
    public final ysb s;

    public bm0(ysb ysbVar, ysb ysbVar2) {
        super(ysbVar);
        this.s = ysbVar2;
    }

    @Override
    public final int V() {
        int a = a(this.c);
        ysb ysbVar = this.s;
        if (ctb.g1(ysbVar) && Color.alpha(ctb.v0(ctb.wa, ysbVar)) != 0) {
            return 0;
        }
        return a;
    }

    @Override
    public final float b() {
        if (ctb.g1(this.s)) {
            return gl.O(1.0f);
        }
        return this.r;
    }

    @Override
    public final float c() {
        if (ctb.g1(this.s)) {
            return gl.O(2.25f);
        }
        return this.n;
    }

    @Override
    public final int g0() {
        ysb ysbVar = this.s;
        if (ctb.g1(ysbVar)) {
            return ctb.v0(ctb.wa, ysbVar);
        }
        return 0;
    }

    @Override
    public final float g1() {
        return gl.O(0.6f);
    }

    @Override
    public final int h1() {
        ysb ysbVar = this.s;
        if (ctb.g1(ysbVar)) {
            return ctb.v0(ctb.ya, ysbVar);
        }
        return 0;
    }

    @Override
    public final int r1() {
        ysb ysbVar = this.s;
        if (ctb.g1(ysbVar)) {
            return ctb.v0(ctb.xa, ysbVar);
        }
        return a(this.b);
    }

    @Override
    public final int u0() {
        int a = a(this.d);
        ysb ysbVar = this.s;
        if (ctb.g1(ysbVar) && Color.alpha(ctb.v0(ctb.wa, ysbVar)) != 0) {
            return 0;
        }
        return a;
    }
}
