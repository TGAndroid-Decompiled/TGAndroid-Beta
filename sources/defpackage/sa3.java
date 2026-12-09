package defpackage;

import java.io.Serializable;
public final class sa3 extends hz2 {
    public Object a;
    public Object b;
    public Serializable c;
    public sg9 d;
    public boolean e;
    public int f;
    public Object h;
    public final xa3 n;
    public int r;

    public sa3(xa3 xa3Var, hz2 hz2Var) {
        super(hz2Var);
        this.n = xa3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.r |= Integer.MIN_VALUE;
        return this.n.h(false, this);
    }
}
