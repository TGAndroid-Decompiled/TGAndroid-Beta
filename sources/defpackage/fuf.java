package defpackage;
public abstract class fuf {
    public dce a(jhe jheVar) {
        return (dce) ice.d.getAndSet(jheVar, dce.d);
    }

    public lce b(jhe jheVar) {
        return (lce) ice.c.getAndSet(jheVar, lce.c);
    }

    public void c(lce lceVar, lce lceVar2) {
        ice.b.lazySet(lceVar, lceVar2);
    }

    public void d(lce lceVar, Thread thread) {
        ice.a.lazySet(lceVar, thread);
    }

    public boolean e(jhe jheVar, dce dceVar, dce dceVar2) {
        return huf.a(ice.d, jheVar, dceVar, dceVar2);
    }

    public boolean f(rce rceVar, Object obj, Object obj2) {
        return huf.a(ice.e, rceVar, obj, obj2);
    }

    public boolean g(rce rceVar, lce lceVar, lce lceVar2) {
        return huf.a(ice.c, rceVar, lceVar, lceVar2);
    }
}
