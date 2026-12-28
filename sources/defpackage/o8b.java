package defpackage;
public final class o8b extends vy2 {
    public p8b a;
    public fr4 b;
    public q8b c;
    public h26 d;
    public Object e;
    public Object f;
    public final p8b h;
    public int n;

    public o8b(p8b p8bVar, uy2 uy2Var) {
        super(uy2Var);
        this.h = p8bVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= Integer.MIN_VALUE;
        this.h.f(null, this);
        return qz2.a;
    }
}
