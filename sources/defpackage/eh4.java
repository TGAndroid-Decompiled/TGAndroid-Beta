package defpackage;

import java.io.FileInputStream;
public final class eh4 extends xy2 {
    public Object a;
    public FileInputStream b;
    public Object c;
    public final fh4 d;
    public int e;

    public eh4(fh4 fh4Var, xy2 xy2Var) {
        super(xy2Var);
        this.d = fh4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return fh4.a(this.d, this);
    }
}
