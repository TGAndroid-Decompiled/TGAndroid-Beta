package defpackage;
public final class mbb implements Runnable {
    public final byte a;
    public final pbb b;

    public mbb(pbb pbbVar, byte b) {
        this.a = b;
        this.b = pbbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pbb pbbVar = this.b;
        switch (b) {
            case 0:
                pbbVar.u = false;
                pbbVar.w = true;
                ds7.f(pbbVar.c).k(330, pbbVar, Boolean.FALSE);
                return;
            case 1:
                pbbVar.z = false;
                return;
            case 2:
                pbbVar.k.clear();
                pbbVar.d(true);
                return;
            default:
                ds7.f(pbbVar.c).k(330, pbbVar);
                return;
        }
    }
}
