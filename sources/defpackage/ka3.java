package defpackage;

import java.io.Serializable;
public final class ka3 extends xy2 {
    public Object a;
    public Object b;
    public Serializable c;
    public mi9 d;
    public boolean e;
    public int f;
    public Object h;
    public final pa3 n;
    public int r;

    public ka3(pa3 pa3Var, xy2 xy2Var) {
        super(xy2Var);
        this.n = pa3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.r |= Integer.MIN_VALUE;
        return this.n.h(false, this);
    }
}
