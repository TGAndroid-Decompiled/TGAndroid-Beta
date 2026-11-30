package defpackage;

import java.io.FileOutputStream;
public final class ke4 extends jx2 {
    public FileOutputStream a;
    public FileOutputStream b;
    public Object c;
    public final le4 d;
    public int e;

    public ke4(le4 le4Var, jx2 jx2Var) {
        super(jx2Var);
        this.d = le4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.b(null, this);
    }
}
