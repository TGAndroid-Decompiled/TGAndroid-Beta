package defpackage;
public final class ldb implements Runnable {
    public final byte a;
    public final odb b;

    public ldb(odb odbVar, byte b) {
        this.a = b;
        this.b = odbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        odb odbVar = this.b;
        switch (b) {
            case 0:
                odbVar.u = false;
                odbVar.w = true;
                yt7.f(odbVar.c).k(332, odbVar, Boolean.FALSE);
                return;
            case 1:
                odbVar.z = false;
                return;
            case 2:
                odbVar.k.clear();
                odbVar.d(true);
                return;
            default:
                yt7.f(odbVar.c).k(332, odbVar);
                return;
        }
    }
}
