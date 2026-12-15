package defpackage;
public final class rfb implements Runnable {
    public final byte a;
    public final ufb b;

    public rfb(ufb ufbVar, byte b) {
        this.a = b;
        this.b = ufbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ufb ufbVar = this.b;
        switch (b) {
            case 0:
                ufbVar.u = false;
                ufbVar.w = true;
                rv7.f(ufbVar.c).k(332, ufbVar, Boolean.FALSE);
                return;
            case 1:
                ufbVar.z = false;
                return;
            case 2:
                ufbVar.k.clear();
                ufbVar.d(true);
                return;
            default:
                rv7.f(ufbVar.c).k(332, ufbVar);
                return;
        }
    }
}
