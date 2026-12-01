package defpackage;
public final class g2f extends i1f {
    @Override
    public final void a(wxe wxeVar, wxe wxeVar2, long j) {
        tze tzeVar = (tze) raf.l(wxeVar, j);
        tze tzeVar2 = (tze) raf.l(wxeVar2, j);
        int size = tzeVar.size();
        int size2 = tzeVar2.size();
        if (size > 0 && size2 > 0) {
            if (!tzeVar.zza()) {
                tzeVar = tzeVar.zza(size2 + size);
            }
            tzeVar.addAll(tzeVar2);
        }
        if (size > 0) {
            tzeVar2 = tzeVar;
        }
        raf.d(j, wxeVar, tzeVar2);
    }

    @Override
    public final void b(long j, Object obj) {
        ((tze) raf.l(obj, j)).zzb();
    }
}
