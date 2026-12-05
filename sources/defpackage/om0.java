package defpackage;

import android.graphics.Color;
public final class om0 extends mm0 {
    public final hvb s;

    public om0(hvb hvbVar, hvb hvbVar2) {
        super(hvbVar);
        this.s = hvbVar2;
    }

    @Override
    public final int V() {
        int a = a(this.c);
        hvb hvbVar = this.s;
        if (lvb.g1(hvbVar) && Color.alpha(lvb.v0(lvb.wa, hvbVar)) != 0) {
            return 0;
        }
        return a;
    }

    @Override
    public final float b() {
        if (lvb.g1(this.s)) {
            return pl.O(1.0f);
        }
        return this.r;
    }

    @Override
    public final float c() {
        if (lvb.g1(this.s)) {
            return pl.O(2.25f);
        }
        return this.n;
    }

    @Override
    public final int m0() {
        hvb hvbVar = this.s;
        if (lvb.g1(hvbVar)) {
            return lvb.v0(lvb.wa, hvbVar);
        }
        return 0;
    }

    @Override
    public final float n1() {
        return pl.O(0.6f);
    }

    @Override
    public final int q1() {
        hvb hvbVar = this.s;
        if (lvb.g1(hvbVar)) {
            return lvb.v0(lvb.ya, hvbVar);
        }
        return 0;
    }

    @Override
    public final int t1() {
        hvb hvbVar = this.s;
        if (lvb.g1(hvbVar)) {
            return lvb.v0(lvb.xa, hvbVar);
        }
        return a(this.b);
    }

    @Override
    public final int w0() {
        int a = a(this.d);
        hvb hvbVar = this.s;
        if (lvb.g1(hvbVar) && Color.alpha(lvb.v0(lvb.wa, hvbVar)) != 0) {
            return 0;
        }
        return a;
    }
}
