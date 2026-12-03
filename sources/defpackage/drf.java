package defpackage;
public final class drf extends frf {
    @Override
    public final void a(long j, Object obj) {
        sof sofVar = (sof) ((kqf) nsf.g(obj, j));
        if (sofVar.a) {
            sofVar.a = false;
        }
    }

    @Override
    public final void b(long j, Object obj, Object obj2) {
        kqf kqfVar = (kqf) nsf.g(obj, j);
        kqf kqfVar2 = (kqf) nsf.g(obj2, j);
        int size = kqfVar.size();
        int size2 = kqfVar2.size();
        if (size > 0 && size2 > 0) {
            if (!((sof) kqfVar).a) {
                kqfVar = kqfVar.zzg(size2 + size);
            }
            kqfVar.addAll(kqfVar2);
        }
        if (size > 0) {
            kqfVar2 = kqfVar;
        }
        nsf.i(obj, j, kqfVar2);
    }
}
