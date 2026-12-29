package defpackage;

import android.graphics.Color;
public final class qn0 extends nn0 {
    public final ule s;

    public qn0(ule uleVar, ule uleVar2) {
        super(uleVar);
        this.s = uleVar2;
    }

    @Override
    public final int D0() {
        ule uleVar = this.s;
        if (yle.h1(uleVar)) {
            return yle.u0(yle.qa, uleVar);
        }
        return 0;
    }

    @Override
    public final int N1() {
        ule uleVar = this.s;
        if (yle.h1(uleVar)) {
            return yle.u0(yle.ra, uleVar);
        }
        return a(this.b);
    }

    @Override
    public final int O0() {
        int a = a(this.d);
        ule uleVar = this.s;
        if (yle.h1(uleVar) && Color.alpha(yle.u0(yle.qa, uleVar)) != 0) {
            return 0;
        }
        return a;
    }

    @Override
    public final float b() {
        if (yle.h1(this.s)) {
            return nm.O(1.0f);
        }
        return this.r;
    }

    @Override
    public final float c() {
        if (yle.h1(this.s)) {
            return nm.O(2.25f);
        }
        return this.n;
    }

    @Override
    public final int k0() {
        int a = a(this.c);
        ule uleVar = this.s;
        if (yle.h1(uleVar) && Color.alpha(yle.u0(yle.qa, uleVar)) != 0) {
            return 0;
        }
        return a;
    }

    @Override
    public final float u1() {
        return nm.O(0.6f);
    }

    @Override
    public final int v1() {
        ule uleVar = this.s;
        if (yle.h1(uleVar)) {
            return yle.u0(yle.sa, uleVar);
        }
        return 0;
    }
}
