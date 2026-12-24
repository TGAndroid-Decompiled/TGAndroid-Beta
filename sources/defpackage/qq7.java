package defpackage;

import java.io.FileInputStream;
import java.nio.channels.FileLock;
public final class qq7 extends oz2 {
    public or7 a;
    public FileInputStream b;
    public FileLock c;
    public boolean d;
    public Object e;
    public final rq7 f;
    public int h;

    public qq7(rq7 rq7Var, nz2 nz2Var) {
        super(nz2Var);
        this.f = rq7Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.h |= Integer.MIN_VALUE;
        return this.f.e(null, this);
    }
}
