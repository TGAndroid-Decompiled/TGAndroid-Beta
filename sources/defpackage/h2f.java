package defpackage;
public final class h2f extends j1f {
    @Override
    public final void a(xxe xxeVar, xxe xxeVar2, long j) {
        uze uzeVar = (uze) saf.l(xxeVar, j);
        uze uzeVar2 = (uze) saf.l(xxeVar2, j);
        int size = uzeVar.size();
        int size2 = uzeVar2.size();
        if (size > 0 && size2 > 0) {
            if (!uzeVar.zza()) {
                uzeVar = uzeVar.zza(size2 + size);
            }
            uzeVar.addAll(uzeVar2);
        }
        if (size > 0) {
            uzeVar2 = uzeVar;
        }
        saf.d(j, xxeVar, uzeVar2);
    }

    @Override
    public final void b(long j, Object obj) {
        ((uze) saf.l(obj, j)).zzb();
    }
}
