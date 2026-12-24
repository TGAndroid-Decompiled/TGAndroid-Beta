package defpackage;

import java.io.Serializable;
public final class od3 extends y13 {
    public Object a;
    public Object b;
    public Serializable c;
    public fq9 d;
    public boolean e;
    public int f;
    public Object h;
    public final td3 n;
    public int r;

    public od3(td3 td3Var, y13 y13Var) {
        super(y13Var);
        this.n = td3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.r |= Integer.MIN_VALUE;
        return this.n.h(false, this);
    }
}
