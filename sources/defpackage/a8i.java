package defpackage;
public abstract class a8i {
    public mpg a(rug rugVar) {
        return (mpg) rpg.d.getAndSet(rugVar, mpg.d);
    }

    public upg b(rug rugVar) {
        return (upg) rpg.c.getAndSet(rugVar, upg.c);
    }

    public void c(upg upgVar, upg upgVar2) {
        rpg.b.lazySet(upgVar, upgVar2);
    }

    public void d(upg upgVar, Thread thread) {
        rpg.a.lazySet(upgVar, thread);
    }

    public boolean e(rug rugVar, mpg mpgVar, mpg mpgVar2) {
        return b8i.a(rpg.d, rugVar, mpgVar, mpgVar2);
    }

    public boolean f(aqg aqgVar, Object obj, Object obj2) {
        return b8i.a(rpg.e, aqgVar, obj, obj2);
    }

    public boolean g(aqg aqgVar, upg upgVar, upg upgVar2) {
        return b8i.a(rpg.c, aqgVar, upgVar, upgVar2);
    }
}
