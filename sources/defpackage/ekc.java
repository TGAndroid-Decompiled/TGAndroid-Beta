package defpackage;
public abstract class ekc {
    public final fkc a = new fkc();

    public final void a() {
        fkc fkcVar = this.a;
        if (!fkcVar.d) {
            fkcVar.d = true;
            synchronized (fkcVar.a) {
                for (AutoCloseable autoCloseable : fkcVar.b.values()) {
                    fkc.a(autoCloseable);
                }
                for (AutoCloseable autoCloseable2 : fkcVar.c) {
                    fkc.a(autoCloseable2);
                }
                fkcVar.c.clear();
            }
        }
        b();
    }

    public void b() {
    }
}
