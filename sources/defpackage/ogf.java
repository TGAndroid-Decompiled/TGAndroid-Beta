package defpackage;
public abstract class ogf {
    public uyd a(a4e a4eVar) {
        return (uyd) zyd.d.getAndSet(a4eVar, uyd.d);
    }

    public czd b(a4e a4eVar) {
        return (czd) zyd.c.getAndSet(a4eVar, czd.c);
    }

    public void c(czd czdVar, czd czdVar2) {
        zyd.b.lazySet(czdVar, czdVar2);
    }

    public void d(czd czdVar, Thread thread) {
        zyd.a.lazySet(czdVar, thread);
    }

    public boolean e(a4e a4eVar, uyd uydVar, uyd uydVar2) {
        return pgf.a(zyd.d, a4eVar, uydVar, uydVar2);
    }

    public boolean f(izd izdVar, Object obj, Object obj2) {
        return pgf.a(zyd.e, izdVar, obj, obj2);
    }

    public boolean g(izd izdVar, czd czdVar, czd czdVar2) {
        return pgf.a(zyd.c, izdVar, czdVar, czdVar2);
    }
}
