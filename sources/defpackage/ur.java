package defpackage;
public final class ur extends sx4 {
    public final ds s;
    public final gs w;

    public ur(gs gsVar, gs gsVar2, ds dsVar) {
        super(gsVar2);
        this.w = gsVar;
        this.s = dsVar;
    }

    @Override
    public final i3b b() {
        return this.s;
    }

    @Override
    public final boolean c() {
        gs gsVar = this.w;
        if (!gsVar.getInternalPopup().a()) {
            gsVar.f.m(xr.b(gsVar), xr.a(gsVar));
            return true;
        }
        return true;
    }
}
