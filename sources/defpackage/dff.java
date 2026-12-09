package defpackage;
public abstract class dff {
    public jxd a(p2e p2eVar) {
        return (jxd) oxd.d.getAndSet(p2eVar, jxd.d);
    }

    public rxd b(p2e p2eVar) {
        return (rxd) oxd.c.getAndSet(p2eVar, rxd.c);
    }

    public void c(rxd rxdVar, rxd rxdVar2) {
        oxd.b.lazySet(rxdVar, rxdVar2);
    }

    public void d(rxd rxdVar, Thread thread) {
        oxd.a.lazySet(rxdVar, thread);
    }

    public boolean e(p2e p2eVar, jxd jxdVar, jxd jxdVar2) {
        return eff.a(oxd.d, p2eVar, jxdVar, jxdVar2);
    }

    public boolean f(xxd xxdVar, Object obj, Object obj2) {
        return eff.a(oxd.e, xxdVar, obj, obj2);
    }

    public boolean g(xxd xxdVar, rxd rxdVar, rxd rxdVar2) {
        return eff.a(oxd.c, xxdVar, rxdVar, rxdVar2);
    }
}
