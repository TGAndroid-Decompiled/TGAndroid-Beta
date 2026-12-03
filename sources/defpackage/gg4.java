package defpackage;

import java.io.FileOutputStream;
public final class gg4 extends xy2 {
    public FileOutputStream a;
    public FileOutputStream b;
    public Object c;
    public final hg4 d;
    public int e;

    public gg4(hg4 hg4Var, xy2 xy2Var) {
        super(xy2Var);
        this.d = hg4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.b(null, this);
    }
}
