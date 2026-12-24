package defpackage;
public abstract class hvc {
    public final ivc a = new ivc();

    public final void a() {
        ivc ivcVar = this.a;
        if (!ivcVar.d) {
            ivcVar.d = true;
            synchronized (ivcVar.a) {
                for (AutoCloseable autoCloseable : ivcVar.b.values()) {
                    ivc.a(autoCloseable);
                }
                for (AutoCloseable autoCloseable2 : ivcVar.c) {
                    ivc.a(autoCloseable2);
                }
                ivcVar.c.clear();
            }
        }
        b();
    }

    public void b() {
    }
}
