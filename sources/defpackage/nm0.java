package defpackage;

import android.graphics.Color;
public final class nm0 extends lm0 {
    public final rtb s;

    public nm0(rtb rtbVar, rtb rtbVar2) {
        super(rtbVar);
        this.s = rtbVar2;
    }

    @Override
    public final int V() {
        int a = a(this.c);
        rtb rtbVar = this.s;
        if (wtb.g1(rtbVar) && Color.alpha(wtb.v0(wtb.wa, rtbVar)) != 0) {
            return 0;
        }
        return a;
    }

    @Override
    public final float b() {
        if (wtb.g1(this.s)) {
            return ol.O(1.0f);
        }
        return this.r;
    }

    @Override
    public final float c() {
        if (wtb.g1(this.s)) {
            return ol.O(2.25f);
        }
        return this.n;
    }

    @Override
    public final int m0() {
        rtb rtbVar = this.s;
        if (wtb.g1(rtbVar)) {
            return wtb.v0(wtb.wa, rtbVar);
        }
        return 0;
    }

    @Override
    public final float m1() {
        return ol.O(0.6f);
    }

    @Override
    public final int p1() {
        rtb rtbVar = this.s;
        if (wtb.g1(rtbVar)) {
            return wtb.v0(wtb.ya, rtbVar);
        }
        return 0;
    }

    @Override
    public final int v0() {
        int a = a(this.d);
        rtb rtbVar = this.s;
        if (wtb.g1(rtbVar) && Color.alpha(wtb.v0(wtb.wa, rtbVar)) != 0) {
            return 0;
        }
        return a;
    }

    @Override
    public final int x1() {
        rtb rtbVar = this.s;
        if (wtb.g1(rtbVar)) {
            return wtb.v0(wtb.xa, rtbVar);
        }
        return a(this.b);
    }
}
