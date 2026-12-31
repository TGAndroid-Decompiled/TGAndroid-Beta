package defpackage;
public final class opa extends ix2 {
    public Object a;
    public on7 b;
    public Object c;
    public final rpa d;
    public int e;

    public opa(rpa rpaVar, hx2 hx2Var) {
        super(hx2Var);
        this.d = rpaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.c(null, this);
    }
}
