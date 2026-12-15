package defpackage;
public final class o3e extends l2e {
    @Override
    public final void a(long j, Object obj) {
        ((xpd) ((e0e) lfe.l(j, obj))).a = false;
    }

    @Override
    public final void b(nyd nydVar, nyd nydVar2, long j) {
        e0e e0eVar = (e0e) lfe.l(j, nydVar);
        e0e e0eVar2 = (e0e) lfe.l(j, nydVar2);
        int size = e0eVar.size();
        int size2 = e0eVar2.size();
        if (size > 0 && size2 > 0) {
            if (!((xpd) e0eVar).a) {
                e0eVar = e0eVar.f(size2 + size);
            }
            e0eVar.addAll(e0eVar2);
        }
        if (size > 0) {
            e0eVar2 = e0eVar;
        }
        lfe.d(j, nydVar, e0eVar2);
    }
}
