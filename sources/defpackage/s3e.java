package defpackage;
public final class s3e extends p2e {
    @Override
    public final void a(long j, Object obj) {
        ((bqd) ((i0e) pfe.l(j, obj))).a = false;
    }

    @Override
    public final void b(ryd rydVar, ryd rydVar2, long j) {
        i0e i0eVar = (i0e) pfe.l(j, rydVar);
        i0e i0eVar2 = (i0e) pfe.l(j, rydVar2);
        int size = i0eVar.size();
        int size2 = i0eVar2.size();
        if (size > 0 && size2 > 0) {
            if (!((bqd) i0eVar).a) {
                i0eVar = i0eVar.f(size2 + size);
            }
            i0eVar.addAll(i0eVar2);
        }
        if (size > 0) {
            i0eVar2 = i0eVar;
        }
        pfe.d(j, rydVar, i0eVar2);
    }
}
