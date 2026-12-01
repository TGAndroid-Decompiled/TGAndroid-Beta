package defpackage;
public abstract class kbf {
    public wtd a(bzd bzdVar) {
        return (wtd) bud.d.getAndSet(bzdVar, wtd.d);
    }

    public eud b(bzd bzdVar) {
        return (eud) bud.c.getAndSet(bzdVar, eud.c);
    }

    public void c(eud eudVar, eud eudVar2) {
        bud.b.lazySet(eudVar, eudVar2);
    }

    public void d(eud eudVar, Thread thread) {
        bud.a.lazySet(eudVar, thread);
    }

    public boolean e(bzd bzdVar, wtd wtdVar, wtd wtdVar2) {
        return mbf.a(bud.d, bzdVar, wtdVar, wtdVar2);
    }

    public boolean f(kud kudVar, Object obj, Object obj2) {
        return mbf.a(bud.e, kudVar, obj, obj2);
    }

    public boolean g(kud kudVar, eud eudVar, eud eudVar2) {
        return mbf.a(bud.c, kudVar, eudVar, eudVar2);
    }
}
