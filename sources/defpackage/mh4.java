package defpackage;

import java.io.FileOutputStream;
public final class mh4 extends oz2 {
    public FileOutputStream a;
    public FileOutputStream b;
    public Object c;
    public final nh4 d;
    public int e;

    public mh4(nh4 nh4Var, oz2 oz2Var) {
        super(oz2Var);
        this.d = nh4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.b(null, this);
    }
}
