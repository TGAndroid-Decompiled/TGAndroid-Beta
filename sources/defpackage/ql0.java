package defpackage;

import android.graphics.Color;
public final class ql0 extends ol0 {
    public final trb s;

    public ql0(trb trbVar, trb trbVar2) {
        super(trbVar);
        this.s = trbVar2;
    }

    @Override
    public final int X() {
        int a = a(this.c);
        trb trbVar = this.s;
        if (xrb.g1(trbVar) && Color.alpha(xrb.v0(xrb.wa, trbVar)) != 0) {
            return 0;
        }
        return a;
    }

    @Override
    public final float b() {
        if (xrb.g1(this.s)) {
            return hl.O(1.0f);
        }
        return this.r;
    }

    @Override
    public final float c() {
        if (xrb.g1(this.s)) {
            return hl.O(2.25f);
        }
        return this.n;
    }

    @Override
    public final float m1() {
        return hl.O(0.6f);
    }

    @Override
    public final int p0() {
        trb trbVar = this.s;
        if (xrb.g1(trbVar)) {
            return xrb.v0(xrb.wa, trbVar);
        }
        return 0;
    }

    @Override
    public final int p1() {
        trb trbVar = this.s;
        if (xrb.g1(trbVar)) {
            return xrb.v0(xrb.ya, trbVar);
        }
        return 0;
    }

    @Override
    public final int x0() {
        int a = a(this.d);
        trb trbVar = this.s;
        if (xrb.g1(trbVar) && Color.alpha(xrb.v0(xrb.wa, trbVar)) != 0) {
            return 0;
        }
        return a;
    }

    @Override
    public final int x1() {
        trb trbVar = this.s;
        if (xrb.g1(trbVar)) {
            return xrb.v0(xrb.xa, trbVar);
        }
        return a(this.b);
    }
}
