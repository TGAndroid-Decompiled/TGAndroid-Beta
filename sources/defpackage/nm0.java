package defpackage;

import android.graphics.Color;
public final class nm0 extends lm0 {
    public final stb s;

    public nm0(stb stbVar, stb stbVar2) {
        super(stbVar);
        this.s = stbVar2;
    }

    @Override
    public final int V() {
        int a = a(this.c);
        stb stbVar = this.s;
        if (xtb.g1(stbVar) && Color.alpha(xtb.v0(xtb.wa, stbVar)) != 0) {
            return 0;
        }
        return a;
    }

    @Override
    public final float b() {
        if (xtb.g1(this.s)) {
            return ol.O(1.0f);
        }
        return this.r;
    }

    @Override
    public final float c() {
        if (xtb.g1(this.s)) {
            return ol.O(2.25f);
        }
        return this.n;
    }

    @Override
    public final int m0() {
        stb stbVar = this.s;
        if (xtb.g1(stbVar)) {
            return xtb.v0(xtb.wa, stbVar);
        }
        return 0;
    }

    @Override
    public final float m1() {
        return ol.O(0.6f);
    }

    @Override
    public final int p1() {
        stb stbVar = this.s;
        if (xtb.g1(stbVar)) {
            return xtb.v0(xtb.ya, stbVar);
        }
        return 0;
    }

    @Override
    public final int v0() {
        int a = a(this.d);
        stb stbVar = this.s;
        if (xtb.g1(stbVar) && Color.alpha(xtb.v0(xtb.wa, stbVar)) != 0) {
            return 0;
        }
        return a;
    }

    @Override
    public final int x1() {
        stb stbVar = this.s;
        if (xtb.g1(stbVar)) {
            return xtb.v0(xtb.xa, stbVar);
        }
        return a(this.b);
    }
}
