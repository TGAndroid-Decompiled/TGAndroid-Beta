package defpackage;

import java.io.FileOutputStream;
public final class ip7 extends rz2 {
    public FileOutputStream a;
    public long b;
    public Object c;
    public final wle d;
    public int e;

    public ip7(wle wleVar, qz2 qz2Var) {
        super(qz2Var);
        this.d = wleVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.i(null, this);
    }
}
