package defpackage;

import android.graphics.Color;
public final class ql0 extends ol0 {
    public final kqb s;

    public ql0(kqb kqbVar, kqb kqbVar2) {
        super(kqbVar);
        this.s = kqbVar2;
    }

    @Override
    public final int X() {
        int a = a(this.c);
        kqb kqbVar = this.s;
        if (pqb.g1(kqbVar) && Color.alpha(pqb.v0(pqb.wa, kqbVar)) != 0) {
            return 0;
        }
        return a;
    }

    @Override
    public final float b() {
        if (pqb.g1(this.s)) {
            return gl.O(1.0f);
        }
        return this.r;
    }

    @Override
    public final float c() {
        if (pqb.g1(this.s)) {
            return gl.O(2.25f);
        }
        return this.n;
    }

    @Override
    public final int m0() {
        kqb kqbVar = this.s;
        if (pqb.g1(kqbVar)) {
            return pqb.v0(pqb.wa, kqbVar);
        }
        return 0;
    }

    @Override
    public final float m1() {
        return gl.O(0.6f);
    }

    @Override
    public final int o1() {
        kqb kqbVar = this.s;
        if (pqb.g1(kqbVar)) {
            return pqb.v0(pqb.ya, kqbVar);
        }
        return 0;
    }

    @Override
    public final int x0() {
        int a = a(this.d);
        kqb kqbVar = this.s;
        if (pqb.g1(kqbVar) && Color.alpha(pqb.v0(pqb.wa, kqbVar)) != 0) {
            return 0;
        }
        return a;
    }

    @Override
    public final int x1() {
        kqb kqbVar = this.s;
        if (pqb.g1(kqbVar)) {
            return pqb.v0(pqb.xa, kqbVar);
        }
        return a(this.b);
    }
}
