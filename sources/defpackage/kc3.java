package defpackage;

import java.io.Serializable;
public final class kc3 extends w03 {
    public Object a;
    public Object b;
    public Serializable c;
    public mo9 d;
    public boolean e;
    public int f;
    public Object h;
    public final pc3 n;
    public int r;

    public kc3(pc3 pc3Var, w03 w03Var) {
        super(w03Var);
        this.n = pc3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.r |= Integer.MIN_VALUE;
        return this.n.h(false, this);
    }
}
