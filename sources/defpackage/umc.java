package defpackage;
public abstract class umc {
    public final vmc a = new vmc();

    public final void a() {
        vmc vmcVar = this.a;
        if (!vmcVar.d) {
            vmcVar.d = true;
            synchronized (vmcVar.a) {
                for (AutoCloseable autoCloseable : vmcVar.b.values()) {
                    vmc.a(autoCloseable);
                }
                for (AutoCloseable autoCloseable2 : vmcVar.c) {
                    vmc.a(autoCloseable2);
                }
                vmcVar.c.clear();
            }
        }
        b();
    }

    public void b() {
    }
}
