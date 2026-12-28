package defpackage;
public abstract class i4i {
    public slg a(wqg wqgVar) {
        return (slg) xlg.d.getAndSet(wqgVar, slg.d);
    }

    public amg b(wqg wqgVar) {
        return (amg) xlg.c.getAndSet(wqgVar, amg.c);
    }

    public void c(amg amgVar, amg amgVar2) {
        xlg.b.lazySet(amgVar, amgVar2);
    }

    public void d(amg amgVar, Thread thread) {
        xlg.a.lazySet(amgVar, thread);
    }

    public boolean e(wqg wqgVar, slg slgVar, slg slgVar2) {
        return l4i.a(xlg.d, wqgVar, slgVar, slgVar2);
    }

    public boolean f(gmg gmgVar, Object obj, Object obj2) {
        return l4i.a(xlg.e, gmgVar, obj, obj2);
    }

    public boolean g(gmg gmgVar, amg amgVar, amg amgVar2) {
        return l4i.a(xlg.c, gmgVar, amgVar, amgVar2);
    }
}
