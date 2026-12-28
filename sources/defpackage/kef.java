package defpackage;
public abstract class kef {
    public final lef a = new lef();

    public final void a() {
        lef lefVar = this.a;
        if (!lefVar.d) {
            lefVar.d = true;
            synchronized (lefVar.a) {
                for (AutoCloseable autoCloseable : lefVar.b.values()) {
                    lef.a(autoCloseable);
                }
                for (AutoCloseable autoCloseable2 : lefVar.c) {
                    lef.a(autoCloseable2);
                }
                lefVar.c.clear();
            }
        }
        b();
    }

    public void b() {
    }
}
