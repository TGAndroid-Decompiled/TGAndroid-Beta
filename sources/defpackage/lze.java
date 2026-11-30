package defpackage;
public final class lze extends nye {
    @Override
    public final void a(bve bveVar, bve bveVar2, long j) {
        ywe yweVar = (ywe) x7f.l(bveVar, j);
        ywe yweVar2 = (ywe) x7f.l(bveVar2, j);
        int size = yweVar.size();
        int size2 = yweVar2.size();
        if (size > 0 && size2 > 0) {
            if (!yweVar.zza()) {
                yweVar = yweVar.zza(size2 + size);
            }
            yweVar.addAll(yweVar2);
        }
        if (size > 0) {
            yweVar2 = yweVar;
        }
        x7f.d(j, bveVar, yweVar2);
    }

    @Override
    public final void b(long j, Object obj) {
        ((ywe) x7f.l(obj, j)).zzb();
    }
}
