package defpackage;
public abstract class vpc {
    public final wpc a = new wpc();

    public final void a() {
        wpc wpcVar = this.a;
        if (!wpcVar.d) {
            wpcVar.d = true;
            synchronized (wpcVar.a) {
                for (AutoCloseable autoCloseable : wpcVar.b.values()) {
                    wpc.a(autoCloseable);
                }
                for (AutoCloseable autoCloseable2 : wpcVar.c) {
                    wpc.a(autoCloseable2);
                }
                wpcVar.c.clear();
            }
        }
        b();
    }

    public void b() {
    }
}
