package defpackage;
public final class cjf extends eif {
    @Override
    public final void a(sef sefVar, sef sefVar2, long j) {
        pgf pgfVar = (pgf) nrf.l(sefVar, j);
        pgf pgfVar2 = (pgf) nrf.l(sefVar2, j);
        int size = pgfVar.size();
        int size2 = pgfVar2.size();
        if (size > 0 && size2 > 0) {
            if (!pgfVar.zza()) {
                pgfVar = pgfVar.zza(size2 + size);
            }
            pgfVar.addAll(pgfVar2);
        }
        if (size > 0) {
            pgfVar2 = pgfVar;
        }
        nrf.d(j, sefVar, pgfVar2);
    }

    @Override
    public final void b(long j, Object obj) {
        ((pgf) nrf.l(obj, j)).zzb();
    }
}
