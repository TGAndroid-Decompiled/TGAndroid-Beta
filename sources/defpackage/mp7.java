package defpackage;

import java.io.FileInputStream;
import java.nio.channels.FileLock;
public final class mp7 extends vy2 {
    public oq7 a;
    public FileInputStream b;
    public FileLock c;
    public boolean d;
    public Object e;
    public final np7 f;
    public int h;

    public mp7(np7 np7Var, uy2 uy2Var) {
        super(uy2Var);
        this.f = np7Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.h |= Integer.MIN_VALUE;
        return this.f.e(null, this);
    }
}
