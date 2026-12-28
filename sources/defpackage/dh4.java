package defpackage;

import java.io.FileInputStream;
public final class dh4 extends vy2 {
    public Object a;
    public FileInputStream b;
    public Object c;
    public final eh4 d;
    public int e;

    public dh4(eh4 eh4Var, vy2 vy2Var) {
        super(vy2Var);
        this.d = eh4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return eh4.a(this.d, this);
    }
}
