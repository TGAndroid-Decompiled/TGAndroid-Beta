package defpackage;
public final class m1e extends i0e {
    @Override
    public final void a(long j, Object obj) {
        ((vnd) ((cyd) jde.l(j, obj))).a = false;
    }

    @Override
    public final void b(lwd lwdVar, lwd lwdVar2, long j) {
        cyd cydVar = (cyd) jde.l(j, lwdVar);
        cyd cydVar2 = (cyd) jde.l(j, lwdVar2);
        int size = cydVar.size();
        int size2 = cydVar2.size();
        if (size > 0 && size2 > 0) {
            if (!((vnd) cydVar).a) {
                cydVar = cydVar.f(size2 + size);
            }
            cydVar.addAll(cydVar2);
        }
        if (size > 0) {
            cydVar2 = cydVar;
        }
        jde.d(j, lwdVar, cydVar2);
    }
}
