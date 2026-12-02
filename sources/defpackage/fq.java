package defpackage;
public final class fq extends nr4 {
    public final oq s;
    public final rq w;

    public fq(rq rqVar, rq rqVar2, oq oqVar) {
        super(rqVar2);
        this.w = rqVar;
        this.s = oqVar;
    }

    @Override
    public final fqa b() {
        return this.s;
    }

    @Override
    public final boolean c() {
        rq rqVar = this.w;
        if (!rqVar.getInternalPopup().a()) {
            rqVar.f.m(iq.b(rqVar), iq.a(rqVar));
            return true;
        }
        return true;
    }
}
