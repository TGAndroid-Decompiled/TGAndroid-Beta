package defpackage;

import java.io.FileInputStream;
import java.nio.channels.FileLock;
public final class rq7 extends xy2 {
    public tr7 a;
    public FileInputStream b;
    public FileLock c;
    public boolean d;
    public Object e;
    public final sq7 f;
    public int h;

    public rq7(sq7 sq7Var, wy2 wy2Var) {
        super(wy2Var);
        this.f = sq7Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.h |= Integer.MIN_VALUE;
        return this.f.e(null, this);
    }
}
