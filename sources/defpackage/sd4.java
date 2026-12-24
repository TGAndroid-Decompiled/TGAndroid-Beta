package defpackage;
public final class sd4 implements hl6, yc7 {
    public final byte a;
    public final Object b;
    public final Object c;

    public sd4(int i, dx8 dx8Var, dx8 dx8Var2) {
        this.a = i;
        this.b = dx8Var;
        this.c = dx8Var2;
    }

    @Override
    public final void a(ha7 ha7Var, int i) {
        ((cd7) this.b).S(ha7Var, i, this.a, (zc7) this.c);
    }

    @Override
    public final void invoke(Object obj) {
        cx8 cx8Var = (cx8) obj;
        byte b = this.a;
        cx8Var.f(b);
        cx8Var.B(b, (dx8) this.b, (dx8) this.c);
    }

    public sd4(cd7 cd7Var, int i, zc7 zc7Var) {
        this.b = cd7Var;
        this.a = i;
        this.c = zc7Var;
    }
}
