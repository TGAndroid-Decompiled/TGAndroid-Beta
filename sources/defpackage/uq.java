package defpackage;
public final class uq extends ow4 {
    public final dr s;
    public final gr w;

    public uq(gr grVar, gr grVar2, dr drVar) {
        super(grVar2);
        this.w = grVar;
        this.s = drVar;
    }

    @Override
    public final u1b b() {
        return this.s;
    }

    @Override
    public final boolean c() {
        gr grVar = this.w;
        if (!grVar.getInternalPopup().a()) {
            grVar.f.l(xq.b(grVar), xq.a(grVar));
            return true;
        }
        return true;
    }
}
