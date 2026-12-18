package defpackage;

import android.graphics.Color;
public final class qn0 extends nn0 {
    public final f6c s;

    public qn0(f6c f6cVar, f6c f6cVar2) {
        super(f6cVar);
        this.s = f6cVar2;
    }

    @Override
    public final float C0() {
        if (j6c.g1(this.s)) {
            return cm.O(1.0f);
        }
        return this.r;
    }

    @Override
    public final int C1() {
        f6c f6cVar = this.s;
        if (j6c.g1(f6cVar)) {
            return j6c.u0(j6c.ra, f6cVar);
        }
        return a(this.b);
    }

    @Override
    public final int G0() {
        int a = a(this.d);
        f6c f6cVar = this.s;
        if (j6c.g1(f6cVar) && Color.alpha(j6c.u0(j6c.qa, f6cVar)) != 0) {
            return 0;
        }
        return a;
    }

    @Override
    public final int O() {
        int a = a(this.c);
        f6c f6cVar = this.s;
        if (j6c.g1(f6cVar) && Color.alpha(j6c.u0(j6c.qa, f6cVar)) != 0) {
            return 0;
        }
        return a;
    }

    @Override
    public final float d1() {
        if (j6c.g1(this.s)) {
            return cm.O(2.25f);
        }
        return this.n;
    }

    @Override
    public final float n1() {
        return cm.O(0.6f);
    }

    @Override
    public final int o1() {
        f6c f6cVar = this.s;
        if (j6c.g1(f6cVar)) {
            return j6c.u0(j6c.sa, f6cVar);
        }
        return 0;
    }

    @Override
    public final int z0() {
        f6c f6cVar = this.s;
        if (j6c.g1(f6cVar)) {
            return j6c.u0(j6c.qa, f6cVar);
        }
        return 0;
    }
}
