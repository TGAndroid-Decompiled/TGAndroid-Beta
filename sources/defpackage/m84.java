package defpackage;
public final class m84 implements zb6, l37 {
    public final byte a;
    public final Object b;
    public final Object c;

    public m84(int i, il8 il8Var, il8 il8Var2) {
        this.a = i;
        this.b = il8Var;
        this.c = il8Var2;
    }

    @Override
    public final void a(u07 u07Var, int i) {
        ((p37) this.b).S(u07Var, i, this.a, (m37) this.c);
    }

    @Override
    public final void invoke(Object obj) {
        hl8 hl8Var = (hl8) obj;
        byte b = this.a;
        hl8Var.e(b);
        hl8Var.A(b, (il8) this.b, (il8) this.c);
    }

    public m84(p37 p37Var, int i, m37 m37Var) {
        this.b = p37Var;
        this.a = i;
        this.c = m37Var;
    }
}
