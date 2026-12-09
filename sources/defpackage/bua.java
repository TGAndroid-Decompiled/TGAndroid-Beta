package defpackage;
public final class bua implements qc6, o7 {
    public final dua a;

    public bua(dua duaVar) {
        this.a = duaVar;
    }

    @Override
    public final void k(int i) {
        d6 d6Var = this.a.a.k0;
        if (d6Var != null) {
            d6Var.b(i);
        }
    }

    @Override
    public final void q0() {
        dua duaVar = this.a;
        duaVar.d();
        duaVar.a.invalidate();
    }

    @Override
    public final boolean u() {
        return false;
    }

    @Override
    public final boolean v(float f) {
        return false;
    }

    @Override
    public final void a() {
    }

    @Override
    public final void s(boolean z) {
    }

    @Override
    public final void z() {
    }
}
