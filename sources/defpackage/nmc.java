package defpackage;
public abstract class nmc {
    public final omc a = new omc();

    public final void a() {
        omc omcVar = this.a;
        if (!omcVar.d) {
            omcVar.d = true;
            synchronized (omcVar.a) {
                for (AutoCloseable autoCloseable : omcVar.b.values()) {
                    omc.a(autoCloseable);
                }
                for (AutoCloseable autoCloseable2 : omcVar.c) {
                    omc.a(autoCloseable2);
                }
                omcVar.c.clear();
            }
        }
        b();
    }

    public void b() {
    }
}
