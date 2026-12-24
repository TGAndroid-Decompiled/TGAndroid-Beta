package defpackage;

import java.io.FileOutputStream;
public final class mq7 extends oz2 {
    public FileOutputStream a;
    public long b;
    public Object c;
    public final gpe d;
    public int e;

    public mq7(gpe gpeVar, nz2 nz2Var) {
        super(nz2Var);
        this.d = gpeVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.i(null, this);
    }
}
