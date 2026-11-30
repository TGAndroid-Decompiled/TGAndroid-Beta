package defpackage;

import java.io.Serializable;
public final class s83 extends jx2 {
    public Object a;
    public Object b;
    public Serializable c;
    public xa9 d;
    public boolean e;
    public int f;
    public Object h;
    public final x83 n;
    public int r;

    public s83(x83 x83Var, jx2 jx2Var) {
        super(jx2Var);
        this.n = x83Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.r |= Integer.MIN_VALUE;
        return this.n.h(false, this);
    }
}
