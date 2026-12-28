package defpackage;

import java.io.FileOutputStream;
public final class ip7 extends vy2 {
    public FileOutputStream a;
    public long b;
    public Object c;
    public final k4i d;
    public int e;

    public ip7(k4i k4iVar, uy2 uy2Var) {
        super(uy2Var);
        this.d = k4iVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.d(null, this);
    }
}
