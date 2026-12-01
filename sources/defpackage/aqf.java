package defpackage;
public final class aqf extends cqf {
    @Override
    public final void a(long j, Object obj) {
        pnf pnfVar = (pnf) ((hpf) krf.g(obj, j));
        if (pnfVar.a) {
            pnfVar.a = false;
        }
    }

    @Override
    public final void b(long j, Object obj, Object obj2) {
        hpf hpfVar = (hpf) krf.g(obj, j);
        hpf hpfVar2 = (hpf) krf.g(obj2, j);
        int size = hpfVar.size();
        int size2 = hpfVar2.size();
        if (size > 0 && size2 > 0) {
            if (!((pnf) hpfVar).a) {
                hpfVar = hpfVar.zzg(size2 + size);
            }
            hpfVar.addAll(hpfVar2);
        }
        if (size > 0) {
            hpfVar2 = hpfVar;
        }
        krf.i(obj, j, hpfVar2);
    }
}
