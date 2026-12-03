package defpackage;

import android.graphics.Color;
public final class om0 extends mm0 {
    public final stb s;

    public om0(stb stbVar, stb stbVar2) {
        super(stbVar);
        this.s = stbVar2;
    }

    @Override
    public final int V() {
        int a = a(this.c);
        stb stbVar = this.s;
        if (wtb.g1(stbVar) && Color.alpha(wtb.v0(wtb.wa, stbVar)) != 0) {
            return 0;
        }
        return a;
    }

    @Override
    public final float b() {
        if (wtb.g1(this.s)) {
            return pl.O(1.0f);
        }
        return this.r;
    }

    @Override
    public final float c() {
        if (wtb.g1(this.s)) {
            return pl.O(2.25f);
        }
        return this.n;
    }

    @Override
    public final int m0() {
        stb stbVar = this.s;
        if (wtb.g1(stbVar)) {
            return wtb.v0(wtb.wa, stbVar);
        }
        return 0;
    }

    @Override
    public final float m1() {
        return pl.O(0.6f);
    }

    @Override
    public final int p1() {
        stb stbVar = this.s;
        if (wtb.g1(stbVar)) {
            return wtb.v0(wtb.ya, stbVar);
        }
        return 0;
    }

    @Override
    public final int v0() {
        int a = a(this.d);
        stb stbVar = this.s;
        if (wtb.g1(stbVar) && Color.alpha(wtb.v0(wtb.wa, stbVar)) != 0) {
            return 0;
        }
        return a;
    }

    @Override
    public final int x1() {
        stb stbVar = this.s;
        if (wtb.g1(stbVar)) {
            return wtb.v0(wtb.xa, stbVar);
        }
        return a(this.b);
    }
}
