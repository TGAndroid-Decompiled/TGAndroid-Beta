package defpackage;
public abstract class fqc {
    public final gqc a = new gqc();

    public final void a() {
        gqc gqcVar = this.a;
        if (!gqcVar.d) {
            gqcVar.d = true;
            synchronized (gqcVar.a) {
                for (AutoCloseable autoCloseable : gqcVar.b.values()) {
                    gqc.a(autoCloseable);
                }
                for (AutoCloseable autoCloseable2 : gqcVar.c) {
                    gqc.a(autoCloseable2);
                }
                gqcVar.c.clear();
            }
        }
        b();
    }

    public void b() {
    }
}
