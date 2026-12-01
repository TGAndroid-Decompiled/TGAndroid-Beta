package defpackage;
public final class gyd extends cxd {
    @Override
    public final void a(long j, Object obj) {
        ((okd) ((wud) dae.l(j, obj))).a = false;
    }

    @Override
    public final void b(ftd ftdVar, ftd ftdVar2, long j) {
        wud wudVar = (wud) dae.l(j, ftdVar);
        wud wudVar2 = (wud) dae.l(j, ftdVar2);
        int size = wudVar.size();
        int size2 = wudVar2.size();
        if (size > 0 && size2 > 0) {
            if (!((okd) wudVar).a) {
                wudVar = wudVar.f(size2 + size);
            }
            wudVar.addAll(wudVar2);
        }
        if (size > 0) {
            wudVar2 = wudVar;
        }
        dae.d(j, ftdVar, wudVar2);
    }
}
