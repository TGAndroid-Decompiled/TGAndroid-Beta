package defpackage;
public abstract class kcf {
    public vud a(b0e b0eVar) {
        return (vud) avd.d.getAndSet(b0eVar, vud.d);
    }

    public dvd b(b0e b0eVar) {
        return (dvd) avd.c.getAndSet(b0eVar, dvd.c);
    }

    public void c(dvd dvdVar, dvd dvdVar2) {
        avd.b.lazySet(dvdVar, dvdVar2);
    }

    public void d(dvd dvdVar, Thread thread) {
        avd.a.lazySet(dvdVar, thread);
    }

    public boolean e(b0e b0eVar, vud vudVar, vud vudVar2) {
        return mcf.a(avd.d, b0eVar, vudVar, vudVar2);
    }

    public boolean f(jvd jvdVar, Object obj, Object obj2) {
        return mcf.a(avd.e, jvdVar, obj, obj2);
    }

    public boolean g(jvd jvdVar, dvd dvdVar, dvd dvdVar2) {
        return mcf.a(avd.c, jvdVar, dvdVar, dvdVar2);
    }
}
