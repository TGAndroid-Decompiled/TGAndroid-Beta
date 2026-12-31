package defpackage;
public final class ppa extends ix2 {
    public on7 a;
    public boolean b;
    public Object c;
    public final rpa d;
    public int e;

    public ppa(rpa rpaVar, hx2 hx2Var) {
        super(hx2Var);
        this.d = rpaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.e(null, this);
    }
}
