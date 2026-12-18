package defpackage;
public abstract class srf {
    public o9e a(tee teeVar) {
        return (o9e) t9e.d.getAndSet(teeVar, o9e.d);
    }

    public w9e b(tee teeVar) {
        return (w9e) t9e.c.getAndSet(teeVar, w9e.c);
    }

    public void c(w9e w9eVar, w9e w9eVar2) {
        t9e.b.lazySet(w9eVar, w9eVar2);
    }

    public void d(w9e w9eVar, Thread thread) {
        t9e.a.lazySet(w9eVar, thread);
    }

    public boolean e(tee teeVar, o9e o9eVar, o9e o9eVar2) {
        return urf.a(t9e.d, teeVar, o9eVar, o9eVar2);
    }

    public boolean f(cae caeVar, Object obj, Object obj2) {
        return urf.a(t9e.e, caeVar, obj, obj2);
    }

    public boolean g(cae caeVar, w9e w9eVar, w9e w9eVar2) {
        return urf.a(t9e.c, caeVar, w9eVar, w9eVar2);
    }
}
