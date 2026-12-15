package defpackage;
public abstract class orc {
    public final prc a = new prc();

    public final void a() {
        prc prcVar = this.a;
        if (!prcVar.d) {
            prcVar.d = true;
            synchronized (prcVar.a) {
                for (AutoCloseable autoCloseable : prcVar.b.values()) {
                    prc.a(autoCloseable);
                }
                for (AutoCloseable autoCloseable2 : prcVar.c) {
                    prc.a(autoCloseable2);
                }
                prcVar.c.clear();
            }
        }
        b();
    }

    public void b() {
    }
}
