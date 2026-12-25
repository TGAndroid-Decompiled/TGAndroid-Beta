package defpackage;

import java.io.FileInputStream;
import java.nio.channels.FileLock;
public final class gw7 extends w13 {
    public ix7 a;
    public FileInputStream b;
    public FileLock c;
    public boolean d;
    public Object e;
    public final hw7 f;
    public int h;

    public gw7(hw7 hw7Var, v13 v13Var) {
        super(v13Var);
        this.f = hw7Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.h |= Integer.MIN_VALUE;
        return this.f.e(null, this);
    }
}
