package defpackage;

import java.io.FileOutputStream;
public final class in7 extends xy2 {
    public FileOutputStream a;
    public long b;
    public Object c;
    public final aje d;
    public int e;

    public in7(aje ajeVar, wy2 wy2Var) {
        super(wy2Var);
        this.d = ajeVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.i(null, this);
    }
}
