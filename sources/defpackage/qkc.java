package defpackage;
public abstract class qkc {
    public final rkc a = new rkc();

    public final void a() {
        rkc rkcVar = this.a;
        if (!rkcVar.d) {
            rkcVar.d = true;
            synchronized (rkcVar.a) {
                for (AutoCloseable autoCloseable : rkcVar.b.values()) {
                    rkc.a(autoCloseable);
                }
                for (AutoCloseable autoCloseable2 : rkcVar.c) {
                    rkc.a(autoCloseable2);
                }
                rkcVar.c.clear();
            }
        }
        b();
    }

    public void b() {
    }
}
