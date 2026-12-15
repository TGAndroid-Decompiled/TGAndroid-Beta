package defpackage;

import java.io.FileInputStream;
import java.nio.channels.FileLock;
public final class ip7 extends rz2 {
    public gq7 a;
    public FileInputStream b;
    public FileLock c;
    public boolean d;
    public Object e;
    public final jp7 f;
    public int h;

    public ip7(jp7 jp7Var, qz2 qz2Var) {
        super(qz2Var);
        this.f = jp7Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.h |= Integer.MIN_VALUE;
        return this.f.e(null, this);
    }
}
