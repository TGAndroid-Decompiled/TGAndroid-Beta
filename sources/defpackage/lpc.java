package defpackage;
public abstract class lpc {
    public final mpc a = new mpc();

    public final void a() {
        mpc mpcVar = this.a;
        if (!mpcVar.d) {
            mpcVar.d = true;
            synchronized (mpcVar.a) {
                for (AutoCloseable autoCloseable : mpcVar.b.values()) {
                    mpc.a(autoCloseable);
                }
                for (AutoCloseable autoCloseable2 : mpcVar.c) {
                    mpc.a(autoCloseable2);
                }
                mpcVar.c.clear();
            }
        }
        b();
    }

    public void b() {
    }
}
