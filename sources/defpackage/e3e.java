package defpackage;
public final class e3e extends b2e {
    @Override
    public final void a(long j, Object obj) {
        ((npd) ((uzd) bfe.l(j, obj))).a = false;
    }

    @Override
    public final void b(dyd dydVar, dyd dydVar2, long j) {
        uzd uzdVar = (uzd) bfe.l(j, dydVar);
        uzd uzdVar2 = (uzd) bfe.l(j, dydVar2);
        int size = uzdVar.size();
        int size2 = uzdVar2.size();
        if (size > 0 && size2 > 0) {
            if (!((npd) uzdVar).a) {
                uzdVar = uzdVar.f(size2 + size);
            }
            uzdVar.addAll(uzdVar2);
        }
        if (size > 0) {
            uzdVar2 = uzdVar;
        }
        bfe.d(j, dydVar, uzdVar2);
    }
}
