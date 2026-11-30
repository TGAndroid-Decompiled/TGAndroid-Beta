package defpackage;
public abstract class gaf {
    public ssd a(zxd zxdVar) {
        return (ssd) xsd.d.getAndSet(zxdVar, ssd.d);
    }

    public atd b(zxd zxdVar) {
        return (atd) xsd.c.getAndSet(zxdVar, atd.c);
    }

    public void c(atd atdVar, atd atdVar2) {
        xsd.b.lazySet(atdVar, atdVar2);
    }

    public void d(atd atdVar, Thread thread) {
        xsd.a.lazySet(atdVar, thread);
    }

    public boolean e(zxd zxdVar, ssd ssdVar, ssd ssdVar2) {
        return iaf.a(xsd.d, zxdVar, ssdVar, ssdVar2);
    }

    public boolean f(gtd gtdVar, Object obj, Object obj2) {
        return iaf.a(xsd.e, gtdVar, obj, obj2);
    }

    public boolean g(gtd gtdVar, atd atdVar, atd atdVar2) {
        return iaf.a(xsd.c, gtdVar, atdVar, atdVar2);
    }
}
