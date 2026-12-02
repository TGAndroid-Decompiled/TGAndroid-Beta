package defpackage;

import java.io.FileInputStream;
public final class df4 extends xy2 {
    public Object a;
    public FileInputStream b;
    public Object c;
    public final ef4 d;
    public int e;

    public df4(ef4 ef4Var, xy2 xy2Var) {
        super(xy2Var);
        this.d = ef4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return ef4.a(this.d, this);
    }
}
