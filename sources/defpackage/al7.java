package defpackage;

import java.io.FileOutputStream;
public final class al7 extends gy2 {
    public FileOutputStream a;
    public long b;
    public Object c;
    public final dee d;
    public int e;

    public al7(dee deeVar, fy2 fy2Var) {
        super(fy2Var);
        this.d = deeVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.i(null, this);
    }
}
