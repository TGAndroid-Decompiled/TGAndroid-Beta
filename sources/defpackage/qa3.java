package defpackage;

import java.io.Serializable;
public final class qa3 extends ez2 {
    public Object a;
    public Object b;
    public Serializable c;
    public jg9 d;
    public boolean e;
    public int f;
    public Object h;
    public final va3 n;
    public int r;

    public qa3(va3 va3Var, ez2 ez2Var) {
        super(ez2Var);
        this.n = va3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.r |= Integer.MIN_VALUE;
        return this.n.h(false, this);
    }
}
