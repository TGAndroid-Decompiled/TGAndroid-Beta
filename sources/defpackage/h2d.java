package defpackage;
public abstract class h2d {
    public final i2d a = new i2d();

    public final void a() {
        i2d i2dVar = this.a;
        if (!i2dVar.d) {
            i2dVar.d = true;
            synchronized (i2dVar.a) {
                for (AutoCloseable autoCloseable : i2dVar.b.values()) {
                    i2d.a(autoCloseable);
                }
                for (AutoCloseable autoCloseable2 : i2dVar.c) {
                    i2d.a(autoCloseable2);
                }
                i2dVar.c.clear();
            }
        }
        b();
    }

    public void b() {
    }
}
