package defpackage;
public final class tdb implements Runnable {
    public final byte a;
    public final wdb b;

    public tdb(wdb wdbVar, byte b) {
        this.a = b;
        this.b = wdbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wdb wdbVar = this.b;
        switch (b) {
            case 0:
                wdbVar.u = false;
                wdbVar.w = true;
                yv7.f(wdbVar.c).k(336, wdbVar, Boolean.FALSE);
                return;
            case 1:
                wdbVar.z = false;
                return;
            case 2:
                wdbVar.k.clear();
                wdbVar.d(true);
                return;
            default:
                yv7.f(wdbVar.c).k(336, wdbVar);
                return;
        }
    }
}
