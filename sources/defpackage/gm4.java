package defpackage;

import java.io.FileOutputStream;
public final class gm4 extends w13 {
    public FileOutputStream a;
    public FileOutputStream b;
    public Object c;
    public final hm4 d;
    public int e;

    public gm4(hm4 hm4Var, w13 w13Var) {
        super(w13Var);
        this.d = hm4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.b(null, this);
    }
}
