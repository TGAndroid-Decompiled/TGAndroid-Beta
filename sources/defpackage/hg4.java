package defpackage;

import java.io.FileOutputStream;
public final class hg4 extends xy2 {
    public FileOutputStream a;
    public FileOutputStream b;
    public Object c;
    public final ig4 d;
    public int e;

    public hg4(ig4 ig4Var, xy2 xy2Var) {
        super(xy2Var);
        this.d = ig4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.b(null, this);
    }
}
