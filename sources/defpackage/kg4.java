package defpackage;

import java.io.FileInputStream;
public final class kg4 extends rz2 {
    public Object a;
    public FileInputStream b;
    public Object c;
    public final lg4 d;
    public int e;

    public kg4(lg4 lg4Var, rz2 rz2Var) {
        super(rz2Var);
        this.d = lg4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return lg4.a(this.d, this);
    }
}
