package defpackage;

import java.io.FileOutputStream;
public final class on7 extends cz2 {
    public FileOutputStream a;
    public long b;
    public Object c;
    public final fje d;
    public int e;

    public on7(fje fjeVar, bz2 bz2Var) {
        super(bz2Var);
        this.d = fjeVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.h(null, this);
    }
}
