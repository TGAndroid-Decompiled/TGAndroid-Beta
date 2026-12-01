package defpackage;
public final class dqf extends fqf {
    @Override
    public final void a(long j, Object obj) {
        snf snfVar = (snf) ((kpf) nrf.g(obj, j));
        if (snfVar.a) {
            snfVar.a = false;
        }
    }

    @Override
    public final void b(long j, Object obj, Object obj2) {
        kpf kpfVar = (kpf) nrf.g(obj, j);
        kpf kpfVar2 = (kpf) nrf.g(obj2, j);
        int size = kpfVar.size();
        int size2 = kpfVar2.size();
        if (size > 0 && size2 > 0) {
            if (!((snf) kpfVar).a) {
                kpfVar = kpfVar.zzg(size2 + size);
            }
            kpfVar.addAll(kpfVar2);
        }
        if (size > 0) {
            kpfVar2 = kpfVar;
        }
        nrf.i(obj, j, kpfVar2);
    }
}
