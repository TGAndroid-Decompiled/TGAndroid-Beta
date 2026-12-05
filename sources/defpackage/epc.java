package defpackage;
public abstract class epc {
    public final fpc a = new fpc();

    public final void a() {
        fpc fpcVar = this.a;
        if (!fpcVar.d) {
            fpcVar.d = true;
            synchronized (fpcVar.a) {
                for (AutoCloseable autoCloseable : fpcVar.b.values()) {
                    fpc.a(autoCloseable);
                }
                for (AutoCloseable autoCloseable2 : fpcVar.c) {
                    fpc.a(autoCloseable2);
                }
                fpcVar.c.clear();
            }
        }
        b();
    }

    public void b() {
    }
}
