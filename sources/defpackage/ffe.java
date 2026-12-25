package defpackage;
public final class ffe extends cee {
    @Override
    public final void a(long j, Object obj) {
        ((o1e) ((vbe) bre.l(j, obj))).a = false;
    }

    @Override
    public final void b(eae eaeVar, eae eaeVar2, long j) {
        vbe vbeVar = (vbe) bre.l(j, eaeVar);
        vbe vbeVar2 = (vbe) bre.l(j, eaeVar2);
        int size = vbeVar.size();
        int size2 = vbeVar2.size();
        if (size > 0 && size2 > 0) {
            if (!((o1e) vbeVar).a) {
                vbeVar = vbeVar.i(size2 + size);
            }
            vbeVar.addAll(vbeVar2);
        }
        if (size > 0) {
            vbeVar2 = vbeVar;
        }
        bre.d(j, eaeVar, vbeVar2);
    }
}
