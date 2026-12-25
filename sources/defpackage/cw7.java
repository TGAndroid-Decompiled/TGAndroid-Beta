package defpackage;

import java.io.FileOutputStream;
public final class cw7 extends w13 {
    public FileOutputStream a;
    public long b;
    public Object c;
    public final zt7 d;
    public int e;

    public cw7(zt7 zt7Var, v13 v13Var) {
        super(v13Var);
        this.d = zt7Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.i(null, this);
    }
}
