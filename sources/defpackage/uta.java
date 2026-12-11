package defpackage;
public final class uta implements pc6, o7 {
    public final wta a;

    public uta(wta wtaVar) {
        this.a = wtaVar;
    }

    @Override
    public final void j(int i) {
        d6 d6Var = this.a.a.k0;
        if (d6Var != null) {
            d6Var.b(i);
        }
    }

    @Override
    public final void p0() {
        wta wtaVar = this.a;
        wtaVar.d();
        wtaVar.a.invalidate();
    }

    @Override
    public final boolean t() {
        return false;
    }

    @Override
    public final boolean u(float f) {
        return false;
    }

    @Override
    public final void a() {
    }

    @Override
    public final void r(boolean z) {
    }

    @Override
    public final void y() {
    }
}
