package defpackage;
public final class k8a extends w03 {
    public zpa a;
    public lw7 b;
    public Object c;
    public final zpa d;
    public int e;

    public k8a(zpa zpaVar, w03 w03Var) {
        super(w03Var);
        this.d = zpaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.a0(this);
    }
}
