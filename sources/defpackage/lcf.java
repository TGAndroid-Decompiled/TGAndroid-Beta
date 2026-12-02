package defpackage;
public abstract class lcf {
    public wud a(c0e c0eVar) {
        return (wud) bvd.d.getAndSet(c0eVar, wud.d);
    }

    public evd b(c0e c0eVar) {
        return (evd) bvd.c.getAndSet(c0eVar, evd.c);
    }

    public void c(evd evdVar, evd evdVar2) {
        bvd.b.lazySet(evdVar, evdVar2);
    }

    public void d(evd evdVar, Thread thread) {
        bvd.a.lazySet(evdVar, thread);
    }

    public boolean e(c0e c0eVar, wud wudVar, wud wudVar2) {
        return ncf.a(bvd.d, c0eVar, wudVar, wudVar2);
    }

    public boolean f(kvd kvdVar, Object obj, Object obj2) {
        return ncf.a(bvd.e, kvdVar, obj, obj2);
    }

    public boolean g(kvd kvdVar, evd evdVar, evd evdVar2) {
        return ncf.a(bvd.c, kvdVar, evdVar, evdVar2);
    }
}
