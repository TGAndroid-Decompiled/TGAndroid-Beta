package defpackage;

import java.io.FileOutputStream;
public final class fg4 extends ix2 {
    public FileOutputStream a;
    public FileOutputStream b;
    public Object c;
    public final gg4 d;
    public int e;

    public fg4(gg4 gg4Var, ix2 ix2Var) {
        super(ix2Var);
        this.d = gg4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.b(null, this);
    }
}
