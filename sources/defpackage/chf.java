package defpackage;
public abstract class chf {
    public izd a(o4e o4eVar) {
        return (izd) nzd.d.getAndSet(o4eVar, izd.d);
    }

    public qzd b(o4e o4eVar) {
        return (qzd) nzd.c.getAndSet(o4eVar, qzd.c);
    }

    public void c(qzd qzdVar, qzd qzdVar2) {
        nzd.b.lazySet(qzdVar, qzdVar2);
    }

    public void d(qzd qzdVar, Thread thread) {
        nzd.a.lazySet(qzdVar, thread);
    }

    public boolean e(o4e o4eVar, izd izdVar, izd izdVar2) {
        return dhf.a(nzd.d, o4eVar, izdVar, izdVar2);
    }

    public boolean f(wzd wzdVar, Object obj, Object obj2) {
        return dhf.a(nzd.e, wzdVar, obj, obj2);
    }

    public boolean g(wzd wzdVar, qzd qzdVar, qzd qzdVar2) {
        return dhf.a(nzd.c, wzdVar, qzdVar, qzdVar2);
    }
}
