package defpackage;
public final class lkf extends njf {
    @Override
    public final void a(bgf bgfVar, bgf bgfVar2, long j) {
        yhf yhfVar = (yhf) wsf.l(bgfVar, j);
        yhf yhfVar2 = (yhf) wsf.l(bgfVar2, j);
        int size = yhfVar.size();
        int size2 = yhfVar2.size();
        if (size > 0 && size2 > 0) {
            if (!yhfVar.zza()) {
                yhfVar = yhfVar.zza(size2 + size);
            }
            yhfVar.addAll(yhfVar2);
        }
        if (size > 0) {
            yhfVar2 = yhfVar;
        }
        wsf.d(j, bgfVar, yhfVar2);
    }

    @Override
    public final void b(long j, Object obj) {
        ((yhf) wsf.l(obj, j)).zzb();
    }
}
