package defpackage;

import java.io.Serializable;
public final class na3 extends cz2 {
    public Object a;
    public Object b;
    public Serializable c;
    public of9 d;
    public boolean e;
    public int f;
    public Object h;
    public final sa3 n;
    public int r;

    public na3(sa3 sa3Var, cz2 cz2Var) {
        super(cz2Var);
        this.n = sa3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.r |= Integer.MIN_VALUE;
        return this.n.h(false, this);
    }
}
