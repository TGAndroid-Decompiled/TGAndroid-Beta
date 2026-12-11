package defpackage;
public final class sq extends cs4 {
    public final br s;
    public final er w;

    public sq(er erVar, er erVar2, br brVar) {
        super(erVar2);
        this.w = erVar;
        this.s = brVar;
    }

    @Override
    public final msa b() {
        return this.s;
    }

    @Override
    public final boolean c() {
        er erVar = this.w;
        if (!erVar.getInternalPopup().a()) {
            erVar.f.m(vq.b(erVar), vq.a(erVar));
            return true;
        }
        return true;
    }
}
