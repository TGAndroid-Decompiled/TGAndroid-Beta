package defpackage;
public final class d4b extends lx2 {
    public e4b a;
    public pn4 b;
    public f4b c;
    public ix5 d;
    public Object e;
    public Object f;
    public final e4b h;
    public int n;

    public d4b(e4b e4bVar, kx2 kx2Var) {
        super(kx2Var);
        this.h = e4bVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= Integer.MIN_VALUE;
        this.h.j(null, this);
        return gy2.a;
    }
}
