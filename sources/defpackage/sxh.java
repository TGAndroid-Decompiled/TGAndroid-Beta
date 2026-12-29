package defpackage;
public final class sxh extends uwh {
    @Override
    public final void a(ith ithVar, ith ithVar2, long j) {
        fvh fvhVar = (fvh) d6i.l(ithVar, j);
        fvh fvhVar2 = (fvh) d6i.l(ithVar2, j);
        int size = fvhVar.size();
        int size2 = fvhVar2.size();
        if (size > 0 && size2 > 0) {
            if (!fvhVar.zza()) {
                fvhVar = fvhVar.zza(size2 + size);
            }
            fvhVar.addAll(fvhVar2);
        }
        if (size > 0) {
            fvhVar2 = fvhVar;
        }
        d6i.d(j, ithVar, fvhVar2);
    }

    @Override
    public final void b(long j, Object obj) {
        ((fvh) d6i.l(obj, j)).zzb();
    }
}
