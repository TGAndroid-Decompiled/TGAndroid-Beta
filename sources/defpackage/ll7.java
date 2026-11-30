package defpackage;

import java.io.FileInputStream;
import java.nio.channels.FileLock;
public final class ll7 extends lx2 {
    public jm7 a;
    public FileInputStream b;
    public FileLock c;
    public boolean d;
    public Object e;
    public final ml7 f;
    public int h;

    public ll7(ml7 ml7Var, kx2 kx2Var) {
        super(kx2Var);
        this.f = ml7Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.h |= Integer.MIN_VALUE;
        return this.f.e(null, this);
    }
}
