package defpackage;
public final class eta implements lb6, o7 {
    public final gta a;

    public eta(gta gtaVar) {
        this.a = gtaVar;
    }

    @Override
    public final void g(int i) {
        d6 d6Var = this.a.a.k0;
        if (d6Var != null) {
            d6Var.b(i);
        }
    }

    @Override
    public final void q0() {
        gta gtaVar = this.a;
        gtaVar.d();
        gtaVar.a.invalidate();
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
