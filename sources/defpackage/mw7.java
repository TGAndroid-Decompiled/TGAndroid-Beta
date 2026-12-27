package defpackage;

import java.io.FileOutputStream;
public final class mw7 extends q13 {
    public FileOutputStream a;
    public long b;
    public Object c;
    public final ju7 d;
    public int e;

    public mw7(ju7 ju7Var, p13 p13Var) {
        super(p13Var);
        this.d = ju7Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.i(null, this);
    }
}
