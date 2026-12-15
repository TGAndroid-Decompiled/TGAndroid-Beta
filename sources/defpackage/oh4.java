package defpackage;

import java.io.FileOutputStream;
public final class oh4 extends rz2 {
    public FileOutputStream a;
    public FileOutputStream b;
    public Object c;
    public final ph4 d;
    public int e;

    public oh4(ph4 ph4Var, rz2 rz2Var) {
        super(rz2Var);
        this.d = ph4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.b(null, this);
    }
}
