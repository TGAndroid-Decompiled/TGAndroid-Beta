package defpackage;
public final class b7e extends y5e {
    @Override
    public final void a(long j, Object obj) {
        ((jtd) ((s3e) yie.l(j, obj))).a = false;
    }

    @Override
    public final void b(b2e b2eVar, b2e b2eVar2, long j) {
        s3e s3eVar = (s3e) yie.l(j, b2eVar);
        s3e s3eVar2 = (s3e) yie.l(j, b2eVar2);
        int size = s3eVar.size();
        int size2 = s3eVar2.size();
        if (size > 0 && size2 > 0) {
            if (!((jtd) s3eVar).a) {
                s3eVar = s3eVar.g(size2 + size);
            }
            s3eVar.addAll(s3eVar2);
        }
        if (size > 0) {
            s3eVar2 = s3eVar;
        }
        yie.d(j, b2eVar, s3eVar2);
    }
}
