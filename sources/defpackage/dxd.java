package defpackage;
public final class dxd extends zvd {
    @Override
    public final void a(long j, Object obj) {
        ((ljd) ((std) b9e.l(j, obj))).a = false;
    }

    @Override
    public final void b(bsd bsdVar, bsd bsdVar2, long j) {
        std stdVar = (std) b9e.l(j, bsdVar);
        std stdVar2 = (std) b9e.l(j, bsdVar2);
        int size = stdVar.size();
        int size2 = stdVar2.size();
        if (size > 0 && size2 > 0) {
            if (!((ljd) stdVar).a) {
                stdVar = stdVar.f(size2 + size);
            }
            stdVar.addAll(stdVar2);
        }
        if (size > 0) {
            stdVar2 = stdVar;
        }
        b9e.d(j, bsdVar, stdVar2);
    }
}
