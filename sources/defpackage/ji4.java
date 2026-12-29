package defpackage;

import java.io.FileOutputStream;
public final class ji4 extends xy2 {
    public FileOutputStream a;
    public FileOutputStream b;
    public Object c;
    public final ki4 d;
    public int e;

    public ji4(ki4 ki4Var, xy2 xy2Var) {
        super(xy2Var);
        this.d = ki4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.b(null, this);
    }
}
