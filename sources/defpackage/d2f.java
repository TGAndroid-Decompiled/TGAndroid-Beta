package defpackage;
public final class d2f extends f1f {
    @Override
    public final void a(txe txeVar, txe txeVar2, long j) {
        qze qzeVar = (qze) oaf.l(txeVar, j);
        qze qzeVar2 = (qze) oaf.l(txeVar2, j);
        int size = qzeVar.size();
        int size2 = qzeVar2.size();
        if (size > 0 && size2 > 0) {
            if (!qzeVar.zza()) {
                qzeVar = qzeVar.zza(size2 + size);
            }
            qzeVar.addAll(qzeVar2);
        }
        if (size > 0) {
            qzeVar2 = qzeVar;
        }
        oaf.d(j, txeVar, qzeVar2);
    }

    @Override
    public final void b(long j, Object obj) {
        ((qze) oaf.l(obj, j)).zzb();
    }
}
