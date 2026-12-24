package defpackage;

import java.io.FileOutputStream;
public final class qw7 extends y13 {
    public FileOutputStream a;
    public long b;
    public Object c;
    public final nu7 d;
    public int e;

    public qw7(nu7 nu7Var, x13 x13Var) {
        super(x13Var);
        this.d = nu7Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.i(null, this);
    }
}
