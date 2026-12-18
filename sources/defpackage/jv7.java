package defpackage;

import java.io.FileInputStream;
import java.nio.channels.FileLock;
public final class jv7 extends w03 {
    public lw7 a;
    public FileInputStream b;
    public FileLock c;
    public boolean d;
    public Object e;
    public final kv7 f;
    public int h;

    public jv7(kv7 kv7Var, v03 v03Var) {
        super(v03Var);
        this.f = kv7Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.h |= Integer.MIN_VALUE;
        return this.f.e(null, this);
    }
}
