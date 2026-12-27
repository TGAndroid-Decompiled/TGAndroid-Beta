package defpackage;

import java.io.FileInputStream;
import java.nio.channels.FileLock;
public final class qw7 extends q13 {
    public sx7 a;
    public FileInputStream b;
    public FileLock c;
    public boolean d;
    public Object e;
    public final rw7 f;
    public int h;

    public qw7(rw7 rw7Var, p13 p13Var) {
        super(p13Var);
        this.f = rw7Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.h |= Integer.MIN_VALUE;
        return this.f.e(null, this);
    }
}
