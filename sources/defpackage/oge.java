package defpackage;
public final class oge extends lfe {
    @Override
    public final void a(long j, Object obj) {
        ((x2e) ((dde) kse.l(j, obj))).a = false;
    }

    @Override
    public final void b(mbe mbeVar, mbe mbeVar2, long j) {
        dde ddeVar = (dde) kse.l(j, mbeVar);
        dde ddeVar2 = (dde) kse.l(j, mbeVar2);
        int size = ddeVar.size();
        int size2 = ddeVar2.size();
        if (size > 0 && size2 > 0) {
            if (!((x2e) ddeVar).a) {
                ddeVar = ddeVar.i(size2 + size);
            }
            ddeVar.addAll(ddeVar2);
        }
        if (size > 0) {
            ddeVar2 = ddeVar;
        }
        kse.d(j, mbeVar, ddeVar2);
    }
}
