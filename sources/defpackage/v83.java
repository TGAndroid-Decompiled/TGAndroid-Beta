package defpackage;

import java.io.Serializable;
public final class v83 extends lx2 {
    public Object a;
    public Object b;
    public Serializable c;
    public ec9 d;
    public boolean e;
    public int f;
    public Object h;
    public final a93 n;
    public int r;

    public v83(a93 a93Var, lx2 lx2Var) {
        super(lx2Var);
        this.n = a93Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.r |= Integer.MIN_VALUE;
        return this.n.h(false, this);
    }
}
