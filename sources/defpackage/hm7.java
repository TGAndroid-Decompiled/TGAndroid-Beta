package defpackage;

import java.io.FileOutputStream;
public final class hm7 extends ey2 {
    public FileOutputStream a;
    public long b;
    public Object c;
    public final nge d;
    public int e;

    public hm7(nge ngeVar, dy2 dy2Var) {
        super(dy2Var);
        this.d = ngeVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.h(null, this);
    }
}
