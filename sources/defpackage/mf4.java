package defpackage;

import java.io.FileOutputStream;
public final class mf4 extends ey2 {
    public FileOutputStream a;
    public FileOutputStream b;
    public Object c;
    public final nf4 d;
    public int e;

    public mf4(nf4 nf4Var, ey2 ey2Var) {
        super(ey2Var);
        this.d = nf4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.b(null, this);
    }
}
