package defpackage;

import java.io.Serializable;
public final class ja3 extends vy2 {
    public Object a;
    public Object b;
    public Serializable c;
    public ug9 d;
    public boolean e;
    public int f;
    public Object h;
    public final oa3 n;
    public int r;

    public ja3(oa3 oa3Var, vy2 vy2Var) {
        super(vy2Var);
        this.n = oa3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.r |= Integer.MIN_VALUE;
        return this.n.h(false, this);
    }
}
