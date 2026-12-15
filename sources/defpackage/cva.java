package defpackage;
public final class cva implements ld6, o7 {
    public final eva a;

    public cva(eva evaVar) {
        this.a = evaVar;
    }

    @Override
    public final void C() {
        eva evaVar = this.a;
        evaVar.d();
        evaVar.a.invalidate();
    }

    @Override
    public final boolean j() {
        return false;
    }

    @Override
    public final void l(int i) {
        d6 d6Var = this.a.a.k0;
        if (d6Var != null) {
            d6Var.b(i);
        }
    }

    @Override
    public final boolean p(float f) {
        return false;
    }

    @Override
    public final void e() {
    }

    @Override
    public final void i(boolean z) {
    }

    @Override
    public final void r() {
    }
}
