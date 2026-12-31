package defpackage;

import android.graphics.Color;
public final class kn0 extends hn0 {
    public final wue s;

    public kn0(wue wueVar, wue wueVar2) {
        super(wueVar);
        this.s = wueVar2;
    }

    @Override
    public final int C0() {
        int a = a(this.d);
        wue wueVar = this.s;
        if (ave.h1(wueVar) && Color.alpha(ave.u0(ave.qa, wueVar)) != 0) {
            return 0;
        }
        return a;
    }

    @Override
    public final int a0() {
        int a = a(this.c);
        wue wueVar = this.s;
        if (ave.h1(wueVar) && Color.alpha(ave.u0(ave.qa, wueVar)) != 0) {
            return 0;
        }
        return a;
    }

    @Override
    public final float b() {
        if (ave.h1(this.s)) {
            return pm.O(1.0f);
        }
        return this.r;
    }

    @Override
    public final float c() {
        if (ave.h1(this.s)) {
            return pm.O(2.25f);
        }
        return this.n;
    }

    @Override
    public final float c1() {
        return pm.O(0.6f);
    }

    @Override
    public final int f1() {
        wue wueVar = this.s;
        if (ave.h1(wueVar)) {
            return ave.u0(ave.sa, wueVar);
        }
        return 0;
    }

    @Override
    public final int o1() {
        wue wueVar = this.s;
        if (ave.h1(wueVar)) {
            return ave.u0(ave.ra, wueVar);
        }
        return a(this.b);
    }

    @Override
    public final int y0() {
        wue wueVar = this.s;
        if (ave.h1(wueVar)) {
            return ave.u0(ave.qa, wueVar);
        }
        return 0;
    }
}
