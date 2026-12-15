package defpackage;

import java.io.FileInputStream;
import java.nio.channels.FileLock;
public final class lp7 extends rz2 {
    public jq7 a;
    public FileInputStream b;
    public FileLock c;
    public boolean d;
    public Object e;
    public final mp7 f;
    public int h;

    public lp7(mp7 mp7Var, qz2 qz2Var) {
        super(qz2Var);
        this.f = mp7Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.h |= Integer.MIN_VALUE;
        return this.f.e(null, this);
    }
}
