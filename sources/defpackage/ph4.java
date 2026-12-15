package defpackage;

import java.io.FileOutputStream;
public final class ph4 extends rz2 {
    public FileOutputStream a;
    public FileOutputStream b;
    public Object c;
    public final qh4 d;
    public int e;

    public ph4(qh4 qh4Var, rz2 rz2Var) {
        super(rz2Var);
        this.d = qh4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.b(null, this);
    }
}
