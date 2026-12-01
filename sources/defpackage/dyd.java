package defpackage;
public final class dyd extends zwd {
    @Override
    public final void a(long j, Object obj) {
        ((lkd) ((tud) aae.l(j, obj))).a = false;
    }

    @Override
    public final void b(ctd ctdVar, ctd ctdVar2, long j) {
        tud tudVar = (tud) aae.l(j, ctdVar);
        tud tudVar2 = (tud) aae.l(j, ctdVar2);
        int size = tudVar.size();
        int size2 = tudVar2.size();
        if (size > 0 && size2 > 0) {
            if (!((lkd) tudVar).a) {
                tudVar = tudVar.f(size2 + size);
            }
            tudVar.addAll(tudVar2);
        }
        if (size > 0) {
            tudVar2 = tudVar;
        }
        aae.d(j, ctdVar, tudVar2);
    }
}
