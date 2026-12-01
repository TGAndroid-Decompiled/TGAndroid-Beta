package defpackage;

import java.io.FileInputStream;
import java.nio.channels.FileLock;
public final class lm7 extends ey2 {
    public jn7 a;
    public FileInputStream b;
    public FileLock c;
    public boolean d;
    public Object e;
    public final mm7 f;
    public int h;

    public lm7(mm7 mm7Var, dy2 dy2Var) {
        super(dy2Var);
        this.f = mm7Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.h |= Integer.MIN_VALUE;
        return this.f.e(null, this);
    }
}
