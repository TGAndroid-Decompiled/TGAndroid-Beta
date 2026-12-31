package defpackage;
public abstract class kqf {
    public final lqf a = new lqf();

    public final void a() {
        lqf lqfVar = this.a;
        if (!lqfVar.d) {
            lqfVar.d = true;
            synchronized (lqfVar.a) {
                for (AutoCloseable autoCloseable : lqfVar.b.values()) {
                    lqf.a(autoCloseable);
                }
                for (AutoCloseable autoCloseable2 : lqfVar.c) {
                    lqf.a(autoCloseable2);
                }
                lqfVar.c.clear();
            }
        }
        b();
    }

    public void b() {
    }
}
