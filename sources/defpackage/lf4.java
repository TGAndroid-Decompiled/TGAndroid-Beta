package defpackage;

import java.io.FileOutputStream;
public final class lf4 extends ey2 {
    public FileOutputStream a;
    public FileOutputStream b;
    public Object c;
    public final mf4 d;
    public int e;

    public lf4(mf4 mf4Var, ey2 ey2Var) {
        super(ey2Var);
        this.d = mf4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.b(null, this);
    }
}
