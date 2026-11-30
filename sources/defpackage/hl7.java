package defpackage;

import java.io.FileOutputStream;
public final class hl7 extends lx2 {
    public FileOutputStream a;
    public long b;
    public Object c;
    public final jfe d;
    public int e;

    public hl7(jfe jfeVar, kx2 kx2Var) {
        super(kx2Var);
        this.d = jfeVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.h(null, this);
    }
}
