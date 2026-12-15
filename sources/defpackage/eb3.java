package defpackage;

import java.io.Serializable;
public final class eb3 extends rz2 {
    public Object a;
    public Object b;
    public Serializable c;
    public oh9 d;
    public boolean e;
    public int f;
    public Object h;
    public final jb3 n;
    public int r;

    public eb3(jb3 jb3Var, rz2 rz2Var) {
        super(rz2Var);
        this.n = jb3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.r |= Integer.MIN_VALUE;
        return this.n.h(false, this);
    }
}
