package defpackage;
public final class m84 implements yb6, k37 {
    public final byte a;
    public final Object b;
    public final Object c;

    public m84(int i, hl8 hl8Var, hl8 hl8Var2) {
        this.a = i;
        this.b = hl8Var;
        this.c = hl8Var2;
    }

    @Override
    public final void a(t07 t07Var, int i) {
        ((o37) this.b).S(t07Var, i, this.a, (l37) this.c);
    }

    @Override
    public final void invoke(Object obj) {
        gl8 gl8Var = (gl8) obj;
        byte b = this.a;
        gl8Var.e(b);
        gl8Var.A(b, (hl8) this.b, (hl8) this.c);
    }

    public m84(o37 o37Var, int i, l37 l37Var) {
        this.b = o37Var;
        this.a = i;
        this.c = l37Var;
    }
}
