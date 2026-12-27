package defpackage;

import android.graphics.Color;
public final class mo0 extends jo0 {
    public final krd s;

    public mo0(krd krdVar, krd krdVar2) {
        super(krdVar);
        this.s = krdVar2;
    }

    @Override
    public final int E1() {
        krd krdVar = this.s;
        if (ord.h1(krdVar)) {
            return ord.u0(ord.ra, krdVar);
        }
        return a(this.b);
    }

    @Override
    public final int G0() {
        int a = a(this.d);
        krd krdVar = this.s;
        if (ord.h1(krdVar) && Color.alpha(ord.u0(ord.qa, krdVar)) != 0) {
            return 0;
        }
        return a;
    }

    @Override
    public final float b() {
        if (ord.h1(this.s)) {
            return an.O(1.0f);
        }
        return this.r;
    }

    @Override
    public final float c() {
        if (ord.h1(this.s)) {
            return an.O(2.25f);
        }
        return this.n;
    }

    @Override
    public final int m0() {
        int a = a(this.c);
        krd krdVar = this.s;
        if (ord.h1(krdVar) && Color.alpha(ord.u0(ord.qa, krdVar)) != 0) {
            return 0;
        }
        return a;
    }

    @Override
    public final float o1() {
        return an.O(0.6f);
    }

    @Override
    public final int p1() {
        krd krdVar = this.s;
        if (ord.h1(krdVar)) {
            return ord.u0(ord.sa, krdVar);
        }
        return 0;
    }

    @Override
    public final int z0() {
        krd krdVar = this.s;
        if (ord.h1(krdVar)) {
            return ord.u0(ord.qa, krdVar);
        }
        return 0;
    }
}
