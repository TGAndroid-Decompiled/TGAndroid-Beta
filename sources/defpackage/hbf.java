package defpackage;
public abstract class hbf {
    public ttd a(yyd yydVar) {
        return (ttd) ytd.d.getAndSet(yydVar, ttd.d);
    }

    public bud b(yyd yydVar) {
        return (bud) ytd.c.getAndSet(yydVar, bud.c);
    }

    public void c(bud budVar, bud budVar2) {
        ytd.b.lazySet(budVar, budVar2);
    }

    public void d(bud budVar, Thread thread) {
        ytd.a.lazySet(budVar, thread);
    }

    public boolean e(yyd yydVar, ttd ttdVar, ttd ttdVar2) {
        return jbf.a(ytd.d, yydVar, ttdVar, ttdVar2);
    }

    public boolean f(hud hudVar, Object obj, Object obj2) {
        return jbf.a(ytd.e, hudVar, obj, obj2);
    }

    public boolean g(hud hudVar, bud budVar, bud budVar2) {
        return jbf.a(ytd.c, hudVar, budVar, budVar2);
    }
}
