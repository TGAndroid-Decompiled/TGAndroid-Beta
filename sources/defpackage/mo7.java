package defpackage;

import java.io.FileInputStream;
import java.nio.channels.FileLock;
public final class mo7 extends ez2 {
    public kp7 a;
    public FileInputStream b;
    public FileLock c;
    public boolean d;
    public Object e;
    public final no7 f;
    public int h;

    public mo7(no7 no7Var, dz2 dz2Var) {
        super(dz2Var);
        this.f = no7Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.h |= Integer.MIN_VALUE;
        return this.f.e(null, this);
    }
}
