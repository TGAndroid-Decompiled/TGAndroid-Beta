package defpackage;
public final class fr extends ot4 {
    public final or s;
    public final rr w;

    public fr(rr rrVar, rr rrVar2, or orVar) {
        super(rrVar2);
        this.w = rrVar;
        this.s = orVar;
    }

    @Override
    public final vta b() {
        return this.s;
    }

    @Override
    public final boolean c() {
        rr rrVar = this.w;
        if (!rrVar.getInternalPopup().a()) {
            rrVar.f.n(ir.b(rrVar), ir.a(rrVar));
            return true;
        }
        return true;
    }
}
