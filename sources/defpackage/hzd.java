package defpackage;
public final class hzd extends dyd {
    @Override
    public final void a(long j, Object obj) {
        ((pld) ((wvd) dbe.l(j, obj))).a = false;
    }

    @Override
    public final void b(fud fudVar, fud fudVar2, long j) {
        wvd wvdVar = (wvd) dbe.l(j, fudVar);
        wvd wvdVar2 = (wvd) dbe.l(j, fudVar2);
        int size = wvdVar.size();
        int size2 = wvdVar2.size();
        if (size > 0 && size2 > 0) {
            if (!((pld) wvdVar).a) {
                wvdVar = wvdVar.f(size2 + size);
            }
            wvdVar.addAll(wvdVar2);
        }
        if (size > 0) {
            wvdVar2 = wvdVar;
        }
        dbe.d(j, fudVar, wvdVar2);
    }
}
