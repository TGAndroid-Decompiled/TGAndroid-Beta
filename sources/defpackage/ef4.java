package defpackage;

import java.io.FileInputStream;
public final class ef4 extends yy2 {
    public Object a;
    public FileInputStream b;
    public Object c;
    public final ff4 d;
    public int e;

    public ef4(ff4 ff4Var, yy2 yy2Var) {
        super(yy2Var);
        this.d = ff4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return ff4.a(this.d, this);
    }
}
