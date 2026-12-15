package defpackage;

import java.io.FileOutputStream;
public final class kp7 extends rz2 {
    public FileOutputStream a;
    public long b;
    public Object c;
    public final yle d;
    public int e;

    public kp7(yle yleVar, qz2 qz2Var) {
        super(qz2Var);
        this.d = yleVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.i(null, this);
    }
}
