package defpackage;
public abstract class g3d {
    public final h3d a = new h3d();

    public final void a() {
        h3d h3dVar = this.a;
        if (!h3dVar.d) {
            h3dVar.d = true;
            synchronized (h3dVar.a) {
                for (AutoCloseable autoCloseable : h3dVar.b.values()) {
                    h3d.a(autoCloseable);
                }
                for (AutoCloseable autoCloseable2 : h3dVar.c) {
                    h3d.a(autoCloseable2);
                }
                h3dVar.c.clear();
            }
        }
        b();
    }

    public void b() {
    }
}
