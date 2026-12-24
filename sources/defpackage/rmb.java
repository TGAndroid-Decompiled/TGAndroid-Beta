package defpackage;
public final class rmb implements Runnable {
    public final byte a;
    public final xnb b;

    public rmb(xnb xnbVar, byte b) {
        this.a = b;
        this.b = xnbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xnb xnbVar = this.b;
        switch (b) {
            case 0:
                xnbVar.j0(false);
                xnbVar.f2 = null;
                return;
            default:
                xnbVar.T();
                return;
        }
    }
}
