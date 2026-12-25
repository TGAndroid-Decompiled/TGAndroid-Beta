package defpackage;

import java.io.FileInputStream;
public final class bl4 extends w13 {
    public Object a;
    public FileInputStream b;
    public Object c;
    public final cl4 d;
    public int e;

    public bl4(cl4 cl4Var, w13 w13Var) {
        super(w13Var);
        this.d = cl4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return cl4.a(this.d, this);
    }
}
