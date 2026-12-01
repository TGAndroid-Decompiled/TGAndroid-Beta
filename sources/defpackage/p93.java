package defpackage;

import java.io.Serializable;
public final class p93 extends ey2 {
    public Object a;
    public Object b;
    public Serializable c;
    public jd9 d;
    public boolean e;
    public int f;
    public Object h;
    public final u93 n;
    public int r;

    public p93(u93 u93Var, ey2 ey2Var) {
        super(ey2Var);
        this.n = u93Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.r |= Integer.MIN_VALUE;
        return this.n.h(false, this);
    }
}
