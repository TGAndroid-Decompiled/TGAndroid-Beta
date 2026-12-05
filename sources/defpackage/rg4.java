package defpackage;

import java.io.FileOutputStream;
public final class rg4 extends xy2 {
    public FileOutputStream a;
    public FileOutputStream b;
    public Object c;
    public final sg4 d;
    public int e;

    public rg4(sg4 sg4Var, xy2 xy2Var) {
        super(xy2Var);
        this.d = sg4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.b(null, this);
    }
}
