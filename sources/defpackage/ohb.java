package defpackage;
public final class ohb implements Runnable {
    public final byte a;
    public final rhb b;

    public ohb(rhb rhbVar, byte b) {
        this.a = b;
        this.b = rhbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rhb rhbVar = this.b;
        switch (b) {
            case 0:
                rhbVar.u = false;
                rhbVar.w = true;
                xw7.f(rhbVar.c).k(335, rhbVar, Boolean.FALSE);
                return;
            case 1:
                rhbVar.z = false;
                return;
            case 2:
                rhbVar.k.clear();
                rhbVar.d(true);
                return;
            default:
                xw7.f(rhbVar.c).k(335, rhbVar);
                return;
        }
    }
}
