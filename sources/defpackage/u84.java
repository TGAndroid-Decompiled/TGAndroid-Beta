package defpackage;
public final class u84 implements ud6, g57 {
    public final byte a;
    public final Object b;
    public final Object c;

    public u84(int i, do8 do8Var, do8 do8Var2) {
        this.a = i;
        this.b = do8Var;
        this.c = do8Var2;
    }

    @Override
    public final void a(p27 p27Var, int i) {
        ((k57) this.b).S(p27Var, i, this.a, (h57) this.c);
    }

    @Override
    public final void invoke(Object obj) {
        co8 co8Var = (co8) obj;
        byte b = this.a;
        co8Var.i(b);
        co8Var.A(b, (do8) this.b, (do8) this.c);
    }

    public u84(k57 k57Var, int i, h57 h57Var) {
        this.b = k57Var;
        this.a = i;
        this.c = h57Var;
    }
}
