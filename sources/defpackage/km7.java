package defpackage;

import java.io.FileInputStream;
import java.nio.channels.FileLock;
public final class km7 extends ey2 {
    public in7 a;
    public FileInputStream b;
    public FileLock c;
    public boolean d;
    public Object e;
    public final lm7 f;
    public int h;

    public km7(lm7 lm7Var, dy2 dy2Var) {
        super(dy2Var);
        this.f = lm7Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.h |= Integer.MIN_VALUE;
        return this.f.e(null, this);
    }
}
