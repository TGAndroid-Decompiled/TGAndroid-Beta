package defpackage;
public final class sp extends tq4 {
    public final bq s;
    public final eq w;

    public sp(eq eqVar, eq eqVar2, bq bqVar) {
        super(eqVar2);
        this.w = eqVar;
        this.s = bqVar;
    }

    @Override
    public final ppa b() {
        return this.s;
    }

    @Override
    public final boolean c() {
        eq eqVar = this.w;
        if (!eqVar.getInternalPopup().a()) {
            eqVar.f.m(vp.b(eqVar), vp.a(eqVar));
            return true;
        }
        return true;
    }
}
