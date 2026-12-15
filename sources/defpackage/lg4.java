package defpackage;

import java.io.FileInputStream;
public final class lg4 extends rz2 {
    public Object a;
    public FileInputStream b;
    public Object c;
    public final mg4 d;
    public int e;

    public lg4(mg4 mg4Var, rz2 rz2Var) {
        super(rz2Var);
        this.d = mg4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return mg4.a(this.d, this);
    }
}
