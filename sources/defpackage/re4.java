package defpackage;

import java.io.FileOutputStream;
public final class re4 extends gy2 {
    public FileOutputStream a;
    public FileOutputStream b;
    public Object c;
    public final se4 d;
    public int e;

    public re4(se4 se4Var, gy2 gy2Var) {
        super(gy2Var);
        this.d = se4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.b(null, this);
    }
}
