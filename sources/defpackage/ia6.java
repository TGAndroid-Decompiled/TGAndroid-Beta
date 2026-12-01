package defpackage;
public final class ia6 extends y1 {
    public final ga6 a;
    public boolean b;
    public int c;

    public ia6(ga6 ga6Var) {
        this.a = ga6Var;
    }

    @Override
    public final boolean b(sk0 sk0Var) {
        if (!(sk0Var instanceof na6)) {
            return false;
        }
        if (this.b && this.c == 1) {
            this.b = false;
        }
        return true;
    }

    @Override
    public final sk0 e() {
        return this.a;
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final tl2 h(tq3 tq3Var) {
        if (tq3Var.h) {
            this.b = true;
            this.c = 0;
        } else if (this.b) {
            this.c++;
        }
        return tl2.a(tq3Var.b);
    }
}
