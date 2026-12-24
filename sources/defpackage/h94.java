package defpackage;
public final class h94 implements gf6, y67 {
    public final byte a;
    public final Object b;
    public final Object c;

    public h94(int i, pq8 pq8Var, pq8 pq8Var2) {
        this.a = i;
        this.b = pq8Var;
        this.c = pq8Var2;
    }

    @Override
    public final void a(g47 g47Var, int i) {
        ((c77) this.b).S(g47Var, i, this.a, (z67) this.c);
    }

    @Override
    public final void invoke(Object obj) {
        oq8 oq8Var = (oq8) obj;
        byte b = this.a;
        oq8Var.i(b);
        oq8Var.A(b, (pq8) this.b, (pq8) this.c);
    }

    public h94(c77 c77Var, int i, z67 z67Var) {
        this.b = c77Var;
        this.a = i;
        this.c = z67Var;
    }
}
