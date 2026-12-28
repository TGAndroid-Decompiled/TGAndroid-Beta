package defpackage;

import java.io.FileOutputStream;
public final class ii4 extends vy2 {
    public FileOutputStream a;
    public FileOutputStream b;
    public Object c;
    public final ji4 d;
    public int e;

    public ii4(ji4 ji4Var, vy2 vy2Var) {
        super(vy2Var);
        this.d = ji4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.b(null, this);
    }
}
