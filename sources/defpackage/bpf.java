package defpackage;
public final class bpf extends dpf {
    @Override
    public final void a(long j, Object obj) {
        qmf qmfVar = (qmf) ((iof) lqf.g(obj, j));
        if (qmfVar.a) {
            qmfVar.a = false;
        }
    }

    @Override
    public final void b(long j, Object obj, Object obj2) {
        iof iofVar = (iof) lqf.g(obj, j);
        iof iofVar2 = (iof) lqf.g(obj2, j);
        int size = iofVar.size();
        int size2 = iofVar2.size();
        if (size > 0 && size2 > 0) {
            if (!((qmf) iofVar).a) {
                iofVar = iofVar.zzg(size2 + size);
            }
            iofVar.addAll(iofVar2);
        }
        if (size > 0) {
            iofVar2 = iofVar;
        }
        lqf.i(obj, j, iofVar2);
    }
}
