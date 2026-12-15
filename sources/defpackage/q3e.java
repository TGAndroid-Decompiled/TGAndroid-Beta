package defpackage;
public final class q3e extends n2e {
    @Override
    public final void a(long j, Object obj) {
        ((zpd) ((g0e) nfe.l(j, obj))).a = false;
    }

    @Override
    public final void b(pyd pydVar, pyd pydVar2, long j) {
        g0e g0eVar = (g0e) nfe.l(j, pydVar);
        g0e g0eVar2 = (g0e) nfe.l(j, pydVar2);
        int size = g0eVar.size();
        int size2 = g0eVar2.size();
        if (size > 0 && size2 > 0) {
            if (!((zpd) g0eVar).a) {
                g0eVar = g0eVar.f(size2 + size);
            }
            g0eVar.addAll(g0eVar2);
        }
        if (size > 0) {
            g0eVar2 = g0eVar;
        }
        nfe.d(j, pydVar, g0eVar2);
    }
}
