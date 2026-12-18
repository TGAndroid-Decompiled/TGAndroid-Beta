package defpackage;

import java.io.FileOutputStream;
public final class el4 extends w03 {
    public FileOutputStream a;
    public FileOutputStream b;
    public Object c;
    public final fl4 d;
    public int e;

    public el4(fl4 fl4Var, w03 w03Var) {
        super(w03Var);
        this.d = fl4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.b(null, this);
    }
}
