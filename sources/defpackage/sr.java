package defpackage;
public final class sr extends mx4 {
    public final bs s;
    public final es w;

    public sr(es esVar, es esVar2, bs bsVar) {
        super(esVar2);
        this.w = esVar;
        this.s = bsVar;
    }

    @Override
    public final a3b b() {
        return this.s;
    }

    @Override
    public final boolean c() {
        es esVar = this.w;
        if (!esVar.getInternalPopup().a()) {
            esVar.f.m(vr.b(esVar), vr.a(esVar));
            return true;
        }
        return true;
    }
}
