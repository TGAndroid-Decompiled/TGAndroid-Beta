package defpackage;

import java.io.FileOutputStream;
public final class gm7 extends ey2 {
    public FileOutputStream a;
    public long b;
    public Object c;
    public final jge d;
    public int e;

    public gm7(jge jgeVar, dy2 dy2Var) {
        super(dy2Var);
        this.d = jgeVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.h(null, this);
    }
}
