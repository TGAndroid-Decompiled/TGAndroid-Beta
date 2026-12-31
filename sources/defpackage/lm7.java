package defpackage;

import java.io.FileInputStream;
import java.nio.channels.FileLock;
public final class lm7 extends ix2 {
    public on7 a;
    public FileInputStream b;
    public FileLock c;
    public boolean d;
    public Object e;
    public final mm7 f;
    public int h;

    public lm7(mm7 mm7Var, hx2 hx2Var) {
        super(hx2Var);
        this.f = mm7Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.h |= Integer.MIN_VALUE;
        return this.f.e(null, this);
    }
}
