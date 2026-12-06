package defpackage;
public abstract class jef {
    public qwd a(w1e w1eVar) {
        return (qwd) vwd.d.getAndSet(w1eVar, qwd.d);
    }

    public ywd b(w1e w1eVar) {
        return (ywd) vwd.c.getAndSet(w1eVar, ywd.c);
    }

    public void c(ywd ywdVar, ywd ywdVar2) {
        vwd.b.lazySet(ywdVar, ywdVar2);
    }

    public void d(ywd ywdVar, Thread thread) {
        vwd.a.lazySet(ywdVar, thread);
    }

    public boolean e(w1e w1eVar, qwd qwdVar, qwd qwdVar2) {
        return kef.a(vwd.d, w1eVar, qwdVar, qwdVar2);
    }

    public boolean f(exd exdVar, Object obj, Object obj2) {
        return kef.a(vwd.e, exdVar, obj, obj2);
    }

    public boolean g(exd exdVar, ywd ywdVar, ywd ywdVar2) {
        return kef.a(vwd.c, exdVar, ywdVar, ywdVar2);
    }
}
