package defpackage;

import java.io.FileOutputStream;
public final class io7 extends ez2 {
    public FileOutputStream a;
    public long b;
    public Object c;
    public final rje d;
    public int e;

    public io7(rje rjeVar, dz2 dz2Var) {
        super(dz2Var);
        this.d = rjeVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.h(null, this);
    }
}
