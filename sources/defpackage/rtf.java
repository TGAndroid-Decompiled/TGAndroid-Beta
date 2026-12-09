package defpackage;
public final class rtf extends ttf {
    @Override
    public final void a(long j, Object obj) {
        grf grfVar = (grf) ((ysf) bvf.g(obj, j));
        if (grfVar.a) {
            grfVar.a = false;
        }
    }

    @Override
    public final void b(long j, Object obj, Object obj2) {
        ysf ysfVar = (ysf) bvf.g(obj, j);
        ysf ysfVar2 = (ysf) bvf.g(obj2, j);
        int size = ysfVar.size();
        int size2 = ysfVar2.size();
        if (size > 0 && size2 > 0) {
            if (!((grf) ysfVar).a) {
                ysfVar = ysfVar.zzg(size2 + size);
            }
            ysfVar.addAll(ysfVar2);
        }
        if (size > 0) {
            ysfVar2 = ysfVar;
        }
        bvf.i(obj, j, ysfVar2);
    }
}
