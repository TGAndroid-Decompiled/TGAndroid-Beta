package defpackage;

import android.graphics.Color;
public final class qn0 extends nn0 {
    public final wie s;

    public qn0(wie wieVar, wie wieVar2) {
        super(wieVar);
        this.s = wieVar2;
    }

    @Override
    public final int D0() {
        wie wieVar = this.s;
        if (aje.h1(wieVar)) {
            return aje.u0(aje.qa, wieVar);
        }
        return 0;
    }

    @Override
    public final int M1() {
        wie wieVar = this.s;
        if (aje.h1(wieVar)) {
            return aje.u0(aje.ra, wieVar);
        }
        return a(this.b);
    }

    @Override
    public final int O0() {
        int a = a(this.d);
        wie wieVar = this.s;
        if (aje.h1(wieVar) && Color.alpha(aje.u0(aje.qa, wieVar)) != 0) {
            return 0;
        }
        return a;
    }

    @Override
    public final float b() {
        if (aje.h1(this.s)) {
            return nm.O(1.0f);
        }
        return this.r;
    }

    @Override
    public final float c() {
        if (aje.h1(this.s)) {
            return nm.O(2.25f);
        }
        return this.n;
    }

    @Override
    public final int l0() {
        int a = a(this.c);
        wie wieVar = this.s;
        if (aje.h1(wieVar) && Color.alpha(aje.u0(aje.qa, wieVar)) != 0) {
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
        wie wieVar = this.s;
        if (aje.h1(wieVar)) {
            return aje.u0(aje.sa, wieVar);
        }
        return 0;
    }
}
