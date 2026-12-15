package defpackage;

import java.io.FileOutputStream;
public final class ep7 extends rz2 {
    public FileOutputStream a;
    public long b;
    public Object c;
    public final kle d;
    public int e;

    public ep7(kle kleVar, qz2 qz2Var) {
        super(qz2Var);
        this.d = kleVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.i(null, this);
    }
}
