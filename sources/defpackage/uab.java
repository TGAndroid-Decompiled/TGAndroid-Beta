package defpackage;
public final class uab implements Runnable {
    public final byte a;
    public final xab b;

    public uab(xab xabVar, byte b) {
        this.a = b;
        this.b = xabVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xab xabVar = this.b;
        switch (b) {
            case 0:
                xabVar.u = false;
                xabVar.w = true;
                or7.f(xabVar.c).k(330, xabVar, Boolean.FALSE);
                return;
            case 1:
                xabVar.z = false;
                return;
            case 2:
                xabVar.k.clear();
                xabVar.d(true);
                return;
            default:
                or7.f(xabVar.c).k(330, xabVar);
                return;
        }
    }
}
