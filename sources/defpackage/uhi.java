package defpackage;
public abstract class uhi {
    public axg a(f2h f2hVar) {
        return (axg) fxg.d.getAndSet(f2hVar, axg.d);
    }

    public ixg b(f2h f2hVar) {
        return (ixg) fxg.c.getAndSet(f2hVar, ixg.c);
    }

    public void c(ixg ixgVar, ixg ixgVar2) {
        fxg.b.lazySet(ixgVar, ixgVar2);
    }

    public void d(ixg ixgVar, Thread thread) {
        fxg.a.lazySet(ixgVar, thread);
    }

    public boolean e(f2h f2hVar, axg axgVar, axg axgVar2) {
        return whi.a(fxg.d, f2hVar, axgVar, axgVar2);
    }

    public boolean f(oxg oxgVar, Object obj, Object obj2) {
        return whi.a(fxg.e, oxgVar, obj, obj2);
    }

    public boolean g(oxg oxgVar, ixg ixgVar, ixg ixgVar2) {
        return whi.a(fxg.c, oxgVar, ixgVar, ixgVar2);
    }
}
