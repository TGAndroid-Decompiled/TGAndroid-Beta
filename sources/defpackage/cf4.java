package defpackage;

import java.io.FileInputStream;
public final class cf4 extends xy2 {
    public Object a;
    public FileInputStream b;
    public Object c;
    public final df4 d;
    public int e;

    public cf4(df4 df4Var, xy2 xy2Var) {
        super(xy2Var);
        this.d = df4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return df4.a(this.d, this);
    }
}
