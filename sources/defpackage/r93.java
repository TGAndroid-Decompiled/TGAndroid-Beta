package defpackage;

import java.io.Serializable;
public final class r93 extends gy2 {
    public Object a;
    public Object b;
    public Serializable c;
    public hb9 d;
    public boolean e;
    public int f;
    public Object h;
    public final w93 n;
    public int r;

    public r93(w93 w93Var, gy2 gy2Var) {
        super(gy2Var);
        this.n = w93Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.r |= Integer.MIN_VALUE;
        return this.n.h(false, this);
    }
}
