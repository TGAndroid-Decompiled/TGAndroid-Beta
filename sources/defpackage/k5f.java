package defpackage;
public final class k5f extends m4f {
    @Override
    public final void a(a1f a1fVar, a1f a1fVar2, long j) {
        x2f x2fVar = (x2f) xdf.l(a1fVar, j);
        x2f x2fVar2 = (x2f) xdf.l(a1fVar2, j);
        int size = x2fVar.size();
        int size2 = x2fVar2.size();
        if (size > 0 && size2 > 0) {
            if (!x2fVar.zza()) {
                x2fVar = x2fVar.zza(size2 + size);
            }
            x2fVar.addAll(x2fVar2);
        }
        if (size > 0) {
            x2fVar2 = x2fVar;
        }
        xdf.d(j, a1fVar, x2fVar2);
    }

    @Override
    public final void b(long j, Object obj) {
        ((x2f) xdf.l(obj, j)).zzb();
    }
}
