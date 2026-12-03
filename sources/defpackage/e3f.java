package defpackage;
public final class e3f extends g2f {
    @Override
    public final void a(uye uyeVar, uye uyeVar2, long j) {
        r0f r0fVar = (r0f) rbf.l(uyeVar, j);
        r0f r0fVar2 = (r0f) rbf.l(uyeVar2, j);
        int size = r0fVar.size();
        int size2 = r0fVar2.size();
        if (size > 0 && size2 > 0) {
            if (!r0fVar.zza()) {
                r0fVar = r0fVar.zza(size2 + size);
            }
            r0fVar.addAll(r0fVar2);
        }
        if (size > 0) {
            r0fVar2 = r0fVar;
        }
        rbf.d(j, uyeVar, r0fVar2);
    }

    @Override
    public final void b(long j, Object obj) {
        ((r0f) rbf.l(obj, j)).zzb();
    }
}
