package defpackage;

import java.io.FileOutputStream;
public final class nq7 extends xy2 {
    public FileOutputStream a;
    public long b;
    public Object c;
    public final d8i d;
    public int e;

    public nq7(d8i d8iVar, wy2 wy2Var) {
        super(wy2Var);
        this.d = d8iVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.d(null, this);
    }
}
