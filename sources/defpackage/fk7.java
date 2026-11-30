package defpackage;

import java.io.FileOutputStream;
public final class fk7 extends jx2 {
    public FileOutputStream a;
    public long b;
    public Object c;
    public final pde d;
    public int e;

    public fk7(pde pdeVar, ix2 ix2Var) {
        super(ix2Var);
        this.d = pdeVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.h(null, this);
    }
}
