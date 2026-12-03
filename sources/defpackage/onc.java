package defpackage;
public abstract class onc {
    public final pnc a = new pnc();

    public final void a() {
        pnc pncVar = this.a;
        if (!pncVar.d) {
            pncVar.d = true;
            synchronized (pncVar.a) {
                for (AutoCloseable autoCloseable : pncVar.b.values()) {
                    pnc.a(autoCloseable);
                }
                for (AutoCloseable autoCloseable2 : pncVar.c) {
                    pnc.a(autoCloseable2);
                }
                pncVar.c.clear();
            }
        }
        b();
    }

    public void b() {
    }
}
