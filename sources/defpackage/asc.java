package defpackage;
public abstract class asc {
    public final bsc a = new bsc();

    public final void a() {
        bsc bscVar = this.a;
        if (!bscVar.d) {
            bscVar.d = true;
            synchronized (bscVar.a) {
                for (AutoCloseable autoCloseable : bscVar.b.values()) {
                    bsc.a(autoCloseable);
                }
                for (AutoCloseable autoCloseable2 : bscVar.c) {
                    bsc.a(autoCloseable2);
                }
                bscVar.c.clear();
            }
        }
        b();
    }

    public void b() {
    }
}
