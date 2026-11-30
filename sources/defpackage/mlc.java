package defpackage;
public abstract class mlc {
    public final nlc a = new nlc();

    public final void a() {
        nlc nlcVar = this.a;
        if (!nlcVar.d) {
            nlcVar.d = true;
            synchronized (nlcVar.a) {
                for (AutoCloseable autoCloseable : nlcVar.b.values()) {
                    nlc.a(autoCloseable);
                }
                for (AutoCloseable autoCloseable2 : nlcVar.c) {
                    nlc.a(autoCloseable2);
                }
                nlcVar.c.clear();
            }
        }
        b();
    }

    public void b() {
    }
}
