package defpackage;

import java.io.FileInputStream;
import java.nio.channels.FileLock;
public final class bn7 extends yy2 {
    public zn7 a;
    public FileInputStream b;
    public FileLock c;
    public boolean d;
    public Object e;
    public final cn7 f;
    public int h;

    public bn7(cn7 cn7Var, xy2 xy2Var) {
        super(xy2Var);
        this.f = cn7Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.h |= Integer.MIN_VALUE;
        return this.f.e(null, this);
    }
}
