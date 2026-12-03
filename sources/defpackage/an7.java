package defpackage;

import java.io.FileInputStream;
import java.nio.channels.FileLock;
public final class an7 extends xy2 {
    public yn7 a;
    public FileInputStream b;
    public FileLock c;
    public boolean d;
    public Object e;
    public final bn7 f;
    public int h;

    public an7(bn7 bn7Var, wy2 wy2Var) {
        super(wy2Var);
        this.f = bn7Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.h |= Integer.MIN_VALUE;
        return this.f.e(null, this);
    }
}
