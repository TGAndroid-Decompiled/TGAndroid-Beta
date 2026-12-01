package defpackage;
public abstract class qmc {
    public final rmc a = new rmc();

    public final void a() {
        rmc rmcVar = this.a;
        if (!rmcVar.d) {
            rmcVar.d = true;
            synchronized (rmcVar.a) {
                for (AutoCloseable autoCloseable : rmcVar.b.values()) {
                    rmc.a(autoCloseable);
                }
                for (AutoCloseable autoCloseable2 : rmcVar.c) {
                    rmc.a(autoCloseable2);
                }
                rmcVar.c.clear();
            }
        }
        b();
    }

    public void b() {
    }
}
