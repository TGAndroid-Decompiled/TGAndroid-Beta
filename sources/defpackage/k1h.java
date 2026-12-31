package defpackage;
public final class k1h extends g0h {
    @Override
    public final void a(long j, Object obj) {
        ((vng) ((ayg) gdh.l(j, obj))).a = false;
    }

    @Override
    public final void b(kwg kwgVar, kwg kwgVar2, long j) {
        ayg aygVar = (ayg) gdh.l(j, kwgVar);
        ayg aygVar2 = (ayg) gdh.l(j, kwgVar2);
        int size = aygVar.size();
        int size2 = aygVar2.size();
        if (size > 0 && size2 > 0) {
            if (!((vng) aygVar).a) {
                aygVar = aygVar.i(size2 + size);
            }
            aygVar.addAll(aygVar2);
        }
        if (size > 0) {
            aygVar2 = aygVar;
        }
        gdh.d(j, kwgVar, aygVar2);
    }
}
