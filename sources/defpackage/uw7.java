package defpackage;

import java.io.FileInputStream;
import java.nio.channels.FileLock;
public final class uw7 extends y13 {
    public wx7 a;
    public FileInputStream b;
    public FileLock c;
    public boolean d;
    public Object e;
    public final vw7 f;
    public int h;

    public uw7(vw7 vw7Var, x13 x13Var) {
        super(x13Var);
        this.f = vw7Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.h |= Integer.MIN_VALUE;
        return this.f.e(null, this);
    }
}
