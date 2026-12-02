package defpackage;
public final class f3f extends h2f {
    @Override
    public final void a(vye vyeVar, vye vyeVar2, long j) {
        s0f s0fVar = (s0f) sbf.l(vyeVar, j);
        s0f s0fVar2 = (s0f) sbf.l(vyeVar2, j);
        int size = s0fVar.size();
        int size2 = s0fVar2.size();
        if (size > 0 && size2 > 0) {
            if (!s0fVar.zza()) {
                s0fVar = s0fVar.zza(size2 + size);
            }
            s0fVar.addAll(s0fVar2);
        }
        if (size > 0) {
            s0fVar2 = s0fVar;
        }
        sbf.d(j, vyeVar, s0fVar2);
    }

    @Override
    public final void b(long j, Object obj) {
        ((s0f) sbf.l(obj, j)).zzb();
    }
}
