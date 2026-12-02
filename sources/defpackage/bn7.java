package defpackage;

import java.io.FileInputStream;
import java.nio.channels.FileLock;
public final class bn7 extends xy2 {
    public zn7 a;
    public FileInputStream b;
    public FileLock c;
    public boolean d;
    public Object e;
    public final cn7 f;
    public int h;

    public bn7(cn7 cn7Var, wy2 wy2Var) {
        super(wy2Var);
        this.f = cn7Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.h |= Integer.MIN_VALUE;
        return this.f.e(null, this);
    }
}
