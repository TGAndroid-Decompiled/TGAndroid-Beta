package defpackage;
public abstract class pnc {
    public final qnc a = new qnc();

    public final void a() {
        qnc qncVar = this.a;
        if (!qncVar.d) {
            qncVar.d = true;
            synchronized (qncVar.a) {
                for (AutoCloseable autoCloseable : qncVar.b.values()) {
                    qnc.a(autoCloseable);
                }
                for (AutoCloseable autoCloseable2 : qncVar.c) {
                    qnc.a(autoCloseable2);
                }
                qncVar.c.clear();
            }
        }
        b();
    }

    public void b() {
    }
}
