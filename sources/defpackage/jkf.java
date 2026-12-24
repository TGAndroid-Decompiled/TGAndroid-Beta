package defpackage;
public abstract class jkf {
    public s2e a(w7e w7eVar) {
        return (s2e) x2e.d.getAndSet(w7eVar, s2e.d);
    }

    public a3e b(w7e w7eVar) {
        return (a3e) x2e.c.getAndSet(w7eVar, a3e.c);
    }

    public void c(a3e a3eVar, a3e a3eVar2) {
        x2e.b.lazySet(a3eVar, a3eVar2);
    }

    public void d(a3e a3eVar, Thread thread) {
        x2e.a.lazySet(a3eVar, thread);
    }

    public boolean e(w7e w7eVar, s2e s2eVar, s2e s2eVar2) {
        return kkf.a(x2e.d, w7eVar, s2eVar, s2eVar2);
    }

    public boolean f(g3e g3eVar, Object obj, Object obj2) {
        return kkf.a(x2e.e, g3eVar, obj, obj2);
    }

    public boolean g(g3e g3eVar, a3e a3eVar, a3e a3eVar2) {
        return kkf.a(x2e.c, g3eVar, a3eVar, a3eVar2);
    }
}
