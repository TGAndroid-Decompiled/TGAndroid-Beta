package defpackage;

import android.graphics.Color;
public final class tm0 extends rm0 {
    public final nvb s;

    public tm0(nvb nvbVar, nvb nvbVar2) {
        super(nvbVar);
        this.s = nvbVar2;
    }

    @Override
    public final int D0() {
        int a = a(this.d);
        nvb nvbVar = this.s;
        if (svb.i1(nvbVar) && Color.alpha(svb.w0(svb.wa, nvbVar)) != 0) {
            return 0;
        }
        return a;
    }

    @Override
    public final int D1() {
        nvb nvbVar = this.s;
        if (svb.i1(nvbVar)) {
            return svb.w0(svb.xa, nvbVar);
        }
        return a(this.b);
    }

    @Override
    public final int U() {
        int a = a(this.c);
        nvb nvbVar = this.s;
        if (svb.i1(nvbVar) && Color.alpha(svb.w0(svb.wa, nvbVar)) != 0) {
            return 0;
        }
        return a;
    }

    @Override
    public final float h1() {
        if (svb.i1(this.s)) {
            return ul.O(2.25f);
        }
        return this.n;
    }

    @Override
    public final float q1() {
        return ul.O(0.6f);
    }

    @Override
    public final int r1() {
        nvb nvbVar = this.s;
        if (svb.i1(nvbVar)) {
            return svb.w0(svb.ya, nvbVar);
        }
        return 0;
    }

    @Override
    public final int s0() {
        nvb nvbVar = this.s;
        if (svb.i1(nvbVar)) {
            return svb.w0(svb.wa, nvbVar);
        }
        return 0;
    }

    @Override
    public final float u0() {
        if (svb.i1(this.s)) {
            return ul.O(1.0f);
        }
        return this.r;
    }
}
