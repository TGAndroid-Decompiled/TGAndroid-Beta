package defpackage;

import java.io.FileInputStream;
import java.nio.channels.FileLock;
public final class mn7 extends xy2 {
    public ko7 a;
    public FileInputStream b;
    public FileLock c;
    public boolean d;
    public Object e;
    public final nn7 f;
    public int h;

    public mn7(nn7 nn7Var, wy2 wy2Var) {
        super(wy2Var);
        this.f = nn7Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.h |= Integer.MIN_VALUE;
        return this.f.e(null, this);
    }
}
