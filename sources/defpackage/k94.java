package defpackage;
public final class k94 implements ue6, v57 {
    public final byte a;
    public final Object b;
    public final Object c;

    public k94(int i, zo8 zo8Var, zo8 zo8Var2) {
        this.a = i;
        this.b = zo8Var;
        this.c = zo8Var2;
    }

    @Override
    public final void a(d37 d37Var, int i) {
        ((z57) this.b).S(d37Var, i, this.a, (w57) this.c);
    }

    @Override
    public final void invoke(Object obj) {
        yo8 yo8Var = (yo8) obj;
        byte b = this.a;
        yo8Var.h(b);
        yo8Var.A(b, (zo8) this.b, (zo8) this.c);
    }

    public k94(z57 z57Var, int i, w57 w57Var) {
        this.b = z57Var;
        this.a = i;
        this.c = w57Var;
    }
}
