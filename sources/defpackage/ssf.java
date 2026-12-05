package defpackage;
public final class ssf extends usf {
    @Override
    public final void a(long j, Object obj) {
        hqf hqfVar = (hqf) ((zrf) cuf.g(obj, j));
        if (hqfVar.a) {
            hqfVar.a = false;
        }
    }

    @Override
    public final void b(long j, Object obj, Object obj2) {
        zrf zrfVar = (zrf) cuf.g(obj, j);
        zrf zrfVar2 = (zrf) cuf.g(obj2, j);
        int size = zrfVar.size();
        int size2 = zrfVar2.size();
        if (size > 0 && size2 > 0) {
            if (!((hqf) zrfVar).a) {
                zrfVar = zrfVar.zzg(size2 + size);
            }
            zrfVar.addAll(zrfVar2);
        }
        if (size > 0) {
            zrfVar2 = zrfVar;
        }
        cuf.i(obj, j, zrfVar2);
    }
}
