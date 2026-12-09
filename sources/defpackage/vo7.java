package defpackage;

import java.io.FileOutputStream;
public final class vo7 extends hz2 {
    public FileOutputStream a;
    public long b;
    public Object c;
    public final yje d;
    public int e;

    public vo7(yje yjeVar, gz2 gz2Var) {
        super(gz2Var);
        this.d = yjeVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.h(null, this);
    }
}
