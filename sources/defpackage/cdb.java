package defpackage;
public final class cdb implements Runnable {
    public final byte a;
    public final fdb b;

    public cdb(fdb fdbVar, byte b) {
        this.a = b;
        this.b = fdbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fdb fdbVar = this.b;
        switch (b) {
            case 0:
                fdbVar.u = false;
                fdbVar.w = true;
                rt7.f(fdbVar.c).k(332, fdbVar, Boolean.FALSE);
                return;
            case 1:
                fdbVar.z = false;
                return;
            case 2:
                fdbVar.k.clear();
                fdbVar.d(true);
                return;
            default:
                rt7.f(fdbVar.c).k(332, fdbVar);
                return;
        }
    }
}
