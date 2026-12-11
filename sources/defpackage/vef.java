package defpackage;
public abstract class vef {
    public cxd a(i2e i2eVar) {
        return (cxd) hxd.d.getAndSet(i2eVar, cxd.d);
    }

    public kxd b(i2e i2eVar) {
        return (kxd) hxd.c.getAndSet(i2eVar, kxd.c);
    }

    public void c(kxd kxdVar, kxd kxdVar2) {
        hxd.b.lazySet(kxdVar, kxdVar2);
    }

    public void d(kxd kxdVar, Thread thread) {
        hxd.a.lazySet(kxdVar, thread);
    }

    public boolean e(i2e i2eVar, cxd cxdVar, cxd cxdVar2) {
        return wef.a(hxd.d, i2eVar, cxdVar, cxdVar2);
    }

    public boolean f(qxd qxdVar, Object obj, Object obj2) {
        return wef.a(hxd.e, qxdVar, obj, obj2);
    }

    public boolean g(qxd qxdVar, kxd kxdVar, kxd kxdVar2) {
        return wef.a(hxd.c, qxdVar, kxdVar, kxdVar2);
    }
}
