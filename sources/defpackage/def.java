package defpackage;
public abstract class def {
    public lwd a(r1e r1eVar) {
        return (lwd) qwd.d.getAndSet(r1eVar, lwd.d);
    }

    public twd b(r1e r1eVar) {
        return (twd) qwd.c.getAndSet(r1eVar, twd.c);
    }

    public void c(twd twdVar, twd twdVar2) {
        qwd.b.lazySet(twdVar, twdVar2);
    }

    public void d(twd twdVar, Thread thread) {
        qwd.a.lazySet(twdVar, thread);
    }

    public boolean e(r1e r1eVar, lwd lwdVar, lwd lwdVar2) {
        return eef.a(qwd.d, r1eVar, lwdVar, lwdVar2);
    }

    public boolean f(zwd zwdVar, Object obj, Object obj2) {
        return eef.a(qwd.e, zwdVar, obj, obj2);
    }

    public boolean g(zwd zwdVar, twd twdVar, twd twdVar2) {
        return eef.a(qwd.c, zwdVar, twdVar, twdVar2);
    }
}
