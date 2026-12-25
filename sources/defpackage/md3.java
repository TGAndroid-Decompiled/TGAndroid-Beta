package defpackage;

import java.io.Serializable;
public final class md3 extends w13 {
    public Object a;
    public Object b;
    public Serializable c;
    public fp9 d;
    public boolean e;
    public int f;
    public Object h;
    public final rd3 n;
    public int r;

    public md3(rd3 rd3Var, w13 w13Var) {
        super(w13Var);
        this.n = rd3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.r |= Integer.MIN_VALUE;
        return this.n.h(false, this);
    }
}
