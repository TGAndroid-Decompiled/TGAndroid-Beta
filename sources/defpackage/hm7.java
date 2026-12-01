package defpackage;

import java.io.FileOutputStream;
public final class hm7 extends ey2 {
    public FileOutputStream a;
    public long b;
    public Object c;
    public final mge d;
    public int e;

    public hm7(mge mgeVar, dy2 dy2Var) {
        super(dy2Var);
        this.d = mgeVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.h(null, this);
    }
}
