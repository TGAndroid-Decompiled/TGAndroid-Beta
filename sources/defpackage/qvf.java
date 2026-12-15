package defpackage;
public final class qvf extends svf {
    @Override
    public final void a(long j, Object obj) {
        ftf ftfVar = (ftf) ((xuf) axf.g(obj, j));
        if (ftfVar.a) {
            ftfVar.a = false;
        }
    }

    @Override
    public final void b(long j, Object obj, Object obj2) {
        xuf xufVar = (xuf) axf.g(obj, j);
        xuf xufVar2 = (xuf) axf.g(obj2, j);
        int size = xufVar.size();
        int size2 = xufVar2.size();
        if (size > 0 && size2 > 0) {
            if (!((ftf) xufVar).a) {
                xufVar = xufVar.zzg(size2 + size);
            }
            xufVar.addAll(xufVar2);
        }
        if (size > 0) {
            xufVar2 = xufVar;
        }
        axf.i(obj, j, xufVar2);
    }
}
