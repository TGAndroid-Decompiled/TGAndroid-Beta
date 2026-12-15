package defpackage;
public abstract class ahf {
    public gzd a(m4e m4eVar) {
        return (gzd) lzd.d.getAndSet(m4eVar, gzd.d);
    }

    public ozd b(m4e m4eVar) {
        return (ozd) lzd.c.getAndSet(m4eVar, ozd.c);
    }

    public void c(ozd ozdVar, ozd ozdVar2) {
        lzd.b.lazySet(ozdVar, ozdVar2);
    }

    public void d(ozd ozdVar, Thread thread) {
        lzd.a.lazySet(ozdVar, thread);
    }

    public boolean e(m4e m4eVar, gzd gzdVar, gzd gzdVar2) {
        return bhf.a(lzd.d, m4eVar, gzdVar, gzdVar2);
    }

    public boolean f(uzd uzdVar, Object obj, Object obj2) {
        return bhf.a(lzd.e, uzdVar, obj, obj2);
    }

    public boolean g(uzd uzdVar, ozd ozdVar, ozd ozdVar2) {
        return bhf.a(lzd.c, uzdVar, ozdVar, ozdVar2);
    }
}
