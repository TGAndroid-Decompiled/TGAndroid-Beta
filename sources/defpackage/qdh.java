package defpackage;
public abstract class qdh {
    public lvf a(p0g p0gVar) {
        return (lvf) qvf.d.getAndSet(p0gVar, lvf.d);
    }

    public tvf b(p0g p0gVar) {
        return (tvf) qvf.c.getAndSet(p0gVar, tvf.c);
    }

    public void c(tvf tvfVar, tvf tvfVar2) {
        qvf.b.lazySet(tvfVar, tvfVar2);
    }

    public void d(tvf tvfVar, Thread thread) {
        qvf.a.lazySet(tvfVar, thread);
    }

    public boolean e(p0g p0gVar, lvf lvfVar, lvf lvfVar2) {
        return rdh.a(qvf.d, p0gVar, lvfVar, lvfVar2);
    }

    public boolean f(zvf zvfVar, Object obj, Object obj2) {
        return rdh.a(qvf.e, zvfVar, obj, obj2);
    }

    public boolean g(zvf zvfVar, tvf tvfVar, tvf tvfVar2) {
        return rdh.a(qvf.c, zvfVar, tvfVar, tvfVar2);
    }
}
