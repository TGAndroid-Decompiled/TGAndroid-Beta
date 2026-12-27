package defpackage;

import java.io.FileOutputStream;
public final class bm4 extends q13 {
    public FileOutputStream a;
    public FileOutputStream b;
    public Object c;
    public final cm4 d;
    public int e;

    public bm4(cm4 cm4Var, q13 q13Var) {
        super(q13Var);
        this.d = cm4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.b(null, this);
    }
}
