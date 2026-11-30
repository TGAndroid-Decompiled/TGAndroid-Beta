package defpackage;

import java.io.FileOutputStream;
public final class qe4 extends lx2 {
    public FileOutputStream a;
    public FileOutputStream b;
    public Object c;
    public final re4 d;
    public int e;

    public qe4(re4 re4Var, lx2 lx2Var) {
        super(lx2Var);
        this.d = re4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.b(null, this);
    }
}
