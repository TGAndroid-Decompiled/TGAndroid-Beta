package defpackage;
public final class t1e extends p0e {
    @Override
    public final void a(long j, Object obj) {
        ((cod) ((jyd) qde.l(j, obj))).a = false;
    }

    @Override
    public final void b(swd swdVar, swd swdVar2, long j) {
        jyd jydVar = (jyd) qde.l(j, swdVar);
        jyd jydVar2 = (jyd) qde.l(j, swdVar2);
        int size = jydVar.size();
        int size2 = jydVar2.size();
        if (size > 0 && size2 > 0) {
            if (!((cod) jydVar).a) {
                jydVar = jydVar.f(size2 + size);
            }
            jydVar.addAll(jydVar2);
        }
        if (size > 0) {
            jydVar2 = jydVar;
        }
        qde.d(j, swdVar, jydVar2);
    }
}
