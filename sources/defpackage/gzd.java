package defpackage;
public final class gzd extends cyd {
    @Override
    public final void a(long j, Object obj) {
        ((old) ((vvd) cbe.l(j, obj))).a = false;
    }

    @Override
    public final void b(eud eudVar, eud eudVar2, long j) {
        vvd vvdVar = (vvd) cbe.l(j, eudVar);
        vvd vvdVar2 = (vvd) cbe.l(j, eudVar2);
        int size = vvdVar.size();
        int size2 = vvdVar2.size();
        if (size > 0 && size2 > 0) {
            if (!((old) vvdVar).a) {
                vvdVar = vvdVar.f(size2 + size);
            }
            vvdVar.addAll(vvdVar2);
        }
        if (size > 0) {
            vvdVar2 = vvdVar;
        }
        cbe.d(j, eudVar, vvdVar2);
    }
}
