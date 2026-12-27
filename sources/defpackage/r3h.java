package defpackage;
public final class r3h extends t2h {
    @Override
    public final void a(hzg hzgVar, hzg hzgVar2, long j) {
        e1h e1hVar = (e1h) cch.l(hzgVar, j);
        e1h e1hVar2 = (e1h) cch.l(hzgVar2, j);
        int size = e1hVar.size();
        int size2 = e1hVar2.size();
        if (size > 0 && size2 > 0) {
            if (!e1hVar.zza()) {
                e1hVar = e1hVar.zza(size2 + size);
            }
            e1hVar.addAll(e1hVar2);
        }
        if (size > 0) {
            e1hVar2 = e1hVar;
        }
        cch.d(j, hzgVar, e1hVar2);
    }

    @Override
    public final void b(long j, Object obj) {
        ((e1h) cch.l(obj, j)).zzb();
    }
}
