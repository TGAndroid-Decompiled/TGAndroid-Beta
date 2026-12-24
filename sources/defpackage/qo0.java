package defpackage;

import android.graphics.Color;
public final class qo0 extends no0 {
    public final h8c s;

    public qo0(h8c h8cVar, h8c h8cVar2) {
        super(h8cVar);
        this.s = h8cVar2;
    }

    @Override
    public final int B1() {
        h8c h8cVar = this.s;
        if (l8c.h1(h8cVar)) {
            return l8c.u0(l8c.ra, h8cVar);
        }
        return a(this.b);
    }

    @Override
    public final int F0() {
        int a = a(this.d);
        h8c h8cVar = this.s;
        if (l8c.h1(h8cVar) && Color.alpha(l8c.u0(l8c.qa, h8cVar)) != 0) {
            return 0;
        }
        return a;
    }

    @Override
    public final float b() {
        if (l8c.h1(this.s)) {
            return cn.O(1.0f);
        }
        return this.r;
    }

    @Override
    public final float c() {
        if (l8c.h1(this.s)) {
            return cn.O(2.25f);
        }
        return this.n;
    }

    @Override
    public final int k0() {
        int a = a(this.c);
        h8c h8cVar = this.s;
        if (l8c.h1(h8cVar) && Color.alpha(l8c.u0(l8c.qa, h8cVar)) != 0) {
            return 0;
        }
        return a;
    }

    @Override
    public final float l1() {
        return cn.O(0.6f);
    }

    @Override
    public final int m1() {
        h8c h8cVar = this.s;
        if (l8c.h1(h8cVar)) {
            return l8c.u0(l8c.sa, h8cVar);
        }
        return 0;
    }

    @Override
    public final int y0() {
        h8c h8cVar = this.s;
        if (l8c.h1(h8cVar)) {
            return l8c.u0(l8c.qa, h8cVar);
        }
        return 0;
    }
}
