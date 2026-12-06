package defpackage;

import java.io.FileInputStream;
import java.nio.channels.FileLock;
public final class sn7 extends cz2 {
    public qo7 a;
    public FileInputStream b;
    public FileLock c;
    public boolean d;
    public Object e;
    public final tn7 f;
    public int h;

    public sn7(tn7 tn7Var, bz2 bz2Var) {
        super(bz2Var);
        this.f = tn7Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.h |= Integer.MIN_VALUE;
        return this.f.e(null, this);
    }
}
