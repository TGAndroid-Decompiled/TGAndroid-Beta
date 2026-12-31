package defpackage;

import java.io.FileOutputStream;
public final class hm7 extends ix2 {
    public FileOutputStream a;
    public long b;
    public Object c;
    public final wii d;
    public int e;

    public hm7(wii wiiVar, hx2 hx2Var) {
        super(hx2Var);
        this.d = wiiVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.l(null, this);
    }
}
