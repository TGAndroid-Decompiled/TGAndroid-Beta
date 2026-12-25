package defpackage;

import android.graphics.Color;
public final class po0 extends mo0 {
    public final z6c s;

    public po0(z6c z6cVar, z6c z6cVar2) {
        super(z6cVar);
        this.s = z6cVar2;
    }

    @Override
    public final int A1() {
        z6c z6cVar = this.s;
        if (d7c.h1(z6cVar)) {
            return d7c.u0(d7c.ra, z6cVar);
        }
        return a(this.b);
    }

    @Override
    public final int E0() {
        int a = a(this.d);
        z6c z6cVar = this.s;
        if (d7c.h1(z6cVar) && Color.alpha(d7c.u0(d7c.qa, z6cVar)) != 0) {
            return 0;
        }
        return a;
    }

    @Override
    public final float b() {
        if (d7c.h1(this.s)) {
            return cn.O(1.0f);
        }
        return this.r;
    }

    @Override
    public final float c() {
        if (d7c.h1(this.s)) {
            return cn.O(2.25f);
        }
        return this.n;
    }

    @Override
    public final int j0() {
        int a = a(this.c);
        z6c z6cVar = this.s;
        if (d7c.h1(z6cVar) && Color.alpha(d7c.u0(d7c.qa, z6cVar)) != 0) {
            return 0;
        }
        return a;
    }

    @Override
    public final float k1() {
        return cn.O(0.6f);
    }

    @Override
    public final int l1() {
        z6c z6cVar = this.s;
        if (d7c.h1(z6cVar)) {
            return d7c.u0(d7c.sa, z6cVar);
        }
        return 0;
    }

    @Override
    public final int x0() {
        z6c z6cVar = this.s;
        if (d7c.h1(z6cVar)) {
            return d7c.u0(d7c.qa, z6cVar);
        }
        return 0;
    }
}
