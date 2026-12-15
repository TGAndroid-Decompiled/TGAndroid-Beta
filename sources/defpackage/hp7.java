package defpackage;

import java.io.FileOutputStream;
public final class hp7 extends rz2 {
    public FileOutputStream a;
    public long b;
    public Object c;
    public final ule d;
    public int e;

    public hp7(ule uleVar, qz2 qz2Var) {
        super(qz2Var);
        this.d = uleVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.i(null, this);
    }
}
