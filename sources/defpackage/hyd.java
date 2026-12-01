package defpackage;
public final class hyd extends dxd {
    @Override
    public final void a(long j, Object obj) {
        ((pkd) ((xud) eae.l(j, obj))).a = false;
    }

    @Override
    public final void b(gtd gtdVar, gtd gtdVar2, long j) {
        xud xudVar = (xud) eae.l(j, gtdVar);
        xud xudVar2 = (xud) eae.l(j, gtdVar2);
        int size = xudVar.size();
        int size2 = xudVar2.size();
        if (size > 0 && size2 > 0) {
            if (!((pkd) xudVar).a) {
                xudVar = xudVar.f(size2 + size);
            }
            xudVar.addAll(xudVar2);
        }
        if (size > 0) {
            xudVar2 = xudVar;
        }
        eae.d(j, gtdVar, xudVar2);
    }
}
