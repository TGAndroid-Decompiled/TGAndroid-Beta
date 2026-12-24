package defpackage;
public abstract class r4d {
    public final s4d a = new s4d();

    public final void a() {
        s4d s4dVar = this.a;
        if (!s4dVar.d) {
            s4dVar.d = true;
            synchronized (s4dVar.a) {
                for (AutoCloseable autoCloseable : s4dVar.b.values()) {
                    s4d.a(autoCloseable);
                }
                for (AutoCloseable autoCloseable2 : s4dVar.c) {
                    s4d.a(autoCloseable2);
                }
                s4dVar.c.clear();
            }
        }
        b();
    }

    public void b() {
    }
}
