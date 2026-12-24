package defpackage;
public final class i8g extends k8g {
    @Override
    public final void a(long j, Object obj) {
        x5g x5gVar = (x5g) ((p7g) s9g.g(obj, j));
        if (x5gVar.a) {
            x5gVar.a = false;
        }
    }

    @Override
    public final void b(long j, Object obj, Object obj2) {
        p7g p7gVar = (p7g) s9g.g(obj, j);
        p7g p7gVar2 = (p7g) s9g.g(obj2, j);
        int size = p7gVar.size();
        int size2 = p7gVar2.size();
        if (size > 0 && size2 > 0) {
            if (!((x5g) p7gVar).a) {
                p7gVar = p7gVar.zzg(size2 + size);
            }
            p7gVar.addAll(p7gVar2);
        }
        if (size > 0) {
            p7gVar2 = p7gVar;
        }
        s9g.i(obj, j, p7gVar2);
    }
}
