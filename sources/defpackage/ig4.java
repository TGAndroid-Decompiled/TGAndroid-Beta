package defpackage;

import java.io.FileOutputStream;
public final class ig4 extends yy2 {
    public FileOutputStream a;
    public FileOutputStream b;
    public Object c;
    public final jg4 d;
    public int e;

    public ig4(jg4 jg4Var, yy2 yy2Var) {
        super(yy2Var);
        this.d = jg4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.b(null, this);
    }
}
