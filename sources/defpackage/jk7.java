package defpackage;

import java.io.FileInputStream;
import java.nio.channels.FileLock;
public final class jk7 extends jx2 {
    public hl7 a;
    public FileInputStream b;
    public FileLock c;
    public boolean d;
    public Object e;
    public final kk7 f;
    public int h;

    public jk7(kk7 kk7Var, ix2 ix2Var) {
        super(ix2Var);
        this.f = kk7Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.h |= Integer.MIN_VALUE;
        return this.f.e(null, this);
    }
}
