package defpackage;

import java.io.FileInputStream;
public final class nf4 extends xy2 {
    public Object a;
    public FileInputStream b;
    public Object c;
    public final of4 d;
    public int e;

    public nf4(of4 of4Var, xy2 xy2Var) {
        super(xy2Var);
        this.d = of4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return of4.a(this.d, this);
    }
}
