package defpackage;

import java.io.Serializable;
public final class ja3 extends yy2 {
    public Object a;
    public Object b;
    public Serializable c;
    public zd9 d;
    public boolean e;
    public int f;
    public Object h;
    public final oa3 n;
    public int r;

    public ja3(oa3 oa3Var, yy2 yy2Var) {
        super(yy2Var);
        this.n = oa3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.r |= Integer.MIN_VALUE;
        return this.n.h(false, this);
    }
}
