package defpackage;
public final class ioa implements v86, m7 {
    public final loa a;

    public ioa(loa loaVar) {
        this.a = loaVar;
    }

    @Override
    public final void A() {
        loa loaVar = this.a;
        loaVar.d();
        loaVar.a.invalidate();
    }

    @Override
    public final void j(int i) {
        d6 d6Var = this.a.a.f0;
        if (d6Var != null) {
            d6Var.b(i);
        }
    }

    @Override
    public final boolean l() {
        return false;
    }

    @Override
    public final boolean n(float f) {
        return false;
    }

    @Override
    public final void c() {
    }

    @Override
    public final void p() {
    }

    @Override
    public final void k(boolean z) {
    }
}
