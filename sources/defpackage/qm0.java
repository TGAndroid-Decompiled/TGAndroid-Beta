package defpackage;

import android.graphics.Color;
public final class qm0 extends om0 {
    public final wqb s;

    public qm0(wqb wqbVar, wqb wqbVar2) {
        super(wqbVar);
        this.s = wqbVar2;
    }

    @Override
    public final int X() {
        int a = a(this.c);
        wqb wqbVar = this.s;
        if (brb.g1(wqbVar) && Color.alpha(brb.v0(brb.wa, wqbVar)) != 0) {
            return 0;
        }
        return a;
    }

    @Override
    public final float b() {
        if (brb.g1(this.s)) {
            return hm.N(1.0f);
        }
        return this.r;
    }

    @Override
    public final float c() {
        if (brb.g1(this.s)) {
            return hm.N(2.25f);
        }
        return this.n;
    }

    @Override
    public final float m1() {
        return hm.N(0.6f);
    }

    @Override
    public final int p0() {
        wqb wqbVar = this.s;
        if (brb.g1(wqbVar)) {
            return brb.v0(brb.wa, wqbVar);
        }
        return 0;
    }

    @Override
    public final int p1() {
        wqb wqbVar = this.s;
        if (brb.g1(wqbVar)) {
            return brb.v0(brb.ya, wqbVar);
        }
        return 0;
    }

    @Override
    public final int x0() {
        int a = a(this.d);
        wqb wqbVar = this.s;
        if (brb.g1(wqbVar) && Color.alpha(brb.v0(brb.wa, wqbVar)) != 0) {
            return 0;
        }
        return a;
    }

    @Override
    public final int x1() {
        wqb wqbVar = this.s;
        if (brb.g1(wqbVar)) {
            return brb.v0(brb.xa, wqbVar);
        }
        return a(this.b);
    }
}
