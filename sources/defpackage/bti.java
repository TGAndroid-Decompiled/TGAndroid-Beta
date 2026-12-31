package defpackage;
public final class bti extends dti {
    @Override
    public final void a(long j, Object obj) {
        qqi qqiVar = (qqi) ((isi) lui.g(obj, j));
        if (qqiVar.a) {
            qqiVar.a = false;
        }
    }

    @Override
    public final void b(long j, Object obj, Object obj2) {
        isi isiVar = (isi) lui.g(obj, j);
        isi isiVar2 = (isi) lui.g(obj2, j);
        int size = isiVar.size();
        int size2 = isiVar2.size();
        if (size > 0 && size2 > 0) {
            if (!((qqi) isiVar).a) {
                isiVar = isiVar.zzg(size2 + size);
            }
            isiVar.addAll(isiVar2);
        }
        if (size > 0) {
            isiVar2 = isiVar;
        }
        lui.i(obj, j, isiVar2);
    }
}
