package defpackage;

import java.io.FileOutputStream;
public final class vg4 extends cz2 {
    public FileOutputStream a;
    public FileOutputStream b;
    public Object c;
    public final wg4 d;
    public int e;

    public vg4(wg4 wg4Var, cz2 cz2Var) {
        super(cz2Var);
        this.d = wg4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.b(null, this);
    }
}
