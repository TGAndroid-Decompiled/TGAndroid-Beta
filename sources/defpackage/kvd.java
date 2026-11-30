package defpackage;
public final class kvd extends hud {
    @Override
    public final void a(long j, Object obj) {
        ((thd) ((asd) h7e.l(j, obj))).a = false;
    }

    @Override
    public final void b(jqd jqdVar, jqd jqdVar2, long j) {
        asd asdVar = (asd) h7e.l(j, jqdVar);
        asd asdVar2 = (asd) h7e.l(j, jqdVar2);
        int size = asdVar.size();
        int size2 = asdVar2.size();
        if (size > 0 && size2 > 0) {
            if (!((thd) asdVar).a) {
                asdVar = asdVar.f(size2 + size);
            }
            asdVar.addAll(asdVar2);
        }
        if (size > 0) {
            asdVar2 = asdVar;
        }
        h7e.d(j, jqdVar, asdVar2);
    }
}
