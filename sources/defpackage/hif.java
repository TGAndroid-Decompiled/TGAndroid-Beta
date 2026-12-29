package defpackage;
public abstract class hif {
    public final iif a = new iif();

    public final void a() {
        iif iifVar = this.a;
        if (!iifVar.d) {
            iifVar.d = true;
            synchronized (iifVar.a) {
                for (AutoCloseable autoCloseable : iifVar.b.values()) {
                    iif.a(autoCloseable);
                }
                for (AutoCloseable autoCloseable2 : iifVar.c) {
                    iif.a(autoCloseable2);
                }
                iifVar.c.clear();
            }
        }
        b();
    }

    public void b() {
    }
}
