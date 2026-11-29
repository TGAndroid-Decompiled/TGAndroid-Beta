package defpackage;

import java.io.FileInputStream;
import java.nio.channels.FileLock;
public final class el7 extends gy2 {
    public cm7 a;
    public FileInputStream b;
    public FileLock c;
    public boolean d;
    public Object e;
    public final fl7 f;
    public int h;

    public el7(fl7 fl7Var, fy2 fy2Var) {
        super(fy2Var);
        this.f = fl7Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.h |= Integer.MIN_VALUE;
        return this.f.e(null, this);
    }
}
