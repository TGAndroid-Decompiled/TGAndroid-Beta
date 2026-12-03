package defpackage;

import java.io.Serializable;
public final class ia3 extends xy2 {
    public Object a;
    public Object b;
    public Serializable c;
    public yd9 d;
    public boolean e;
    public int f;
    public Object h;
    public final na3 n;
    public int r;

    public ia3(na3 na3Var, xy2 xy2Var) {
        super(xy2Var);
        this.n = na3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.r |= Integer.MIN_VALUE;
        return this.n.h(false, this);
    }
}
