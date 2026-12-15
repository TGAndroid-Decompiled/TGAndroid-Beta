package defpackage;
public final class d7f extends f6f {
    @Override
    public final void a(t2f t2fVar, t2f t2fVar2, long j) {
        q4f q4fVar = (q4f) pff.l(t2fVar, j);
        q4f q4fVar2 = (q4f) pff.l(t2fVar2, j);
        int size = q4fVar.size();
        int size2 = q4fVar2.size();
        if (size > 0 && size2 > 0) {
            if (!q4fVar.zza()) {
                q4fVar = q4fVar.zza(size2 + size);
            }
            q4fVar.addAll(q4fVar2);
        }
        if (size > 0) {
            q4fVar2 = q4fVar;
        }
        pff.d(j, t2fVar, q4fVar2);
    }

    @Override
    public final void b(long j, Object obj) {
        ((q4f) pff.l(obj, j)).zzb();
    }
}
