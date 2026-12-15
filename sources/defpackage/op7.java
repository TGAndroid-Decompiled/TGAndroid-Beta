package defpackage;

import java.io.FileInputStream;
import java.nio.channels.FileLock;
public final class op7 extends rz2 {
    public mq7 a;
    public FileInputStream b;
    public FileLock c;
    public boolean d;
    public Object e;
    public final pp7 f;
    public int h;

    public op7(pp7 pp7Var, qz2 qz2Var) {
        super(qz2Var);
        this.f = pp7Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.h |= Integer.MIN_VALUE;
        return this.f.e(null, this);
    }
}
