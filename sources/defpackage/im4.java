package defpackage;

import java.io.FileOutputStream;
public final class im4 extends y13 {
    public FileOutputStream a;
    public FileOutputStream b;
    public Object c;
    public final jm4 d;
    public int e;

    public im4(jm4 jm4Var, y13 y13Var) {
        super(y13Var);
        this.d = jm4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.b(null, this);
    }
}
