package defpackage;

import java.io.FileOutputStream;
public final class fv7 extends w03 {
    public FileOutputStream a;
    public long b;
    public Object c;
    public final bt7 d;
    public int e;

    public fv7(bt7 bt7Var, v03 v03Var) {
        super(v03Var);
        this.d = bt7Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.d(null, this);
    }
}
