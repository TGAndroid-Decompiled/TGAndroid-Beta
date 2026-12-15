package defpackage;
public final class sfb implements Runnable {
    public final byte a;
    public final vfb b;

    public sfb(vfb vfbVar, byte b) {
        this.a = b;
        this.b = vfbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vfb vfbVar = this.b;
        switch (b) {
            case 0:
                vfbVar.u = false;
                vfbVar.w = true;
                sv7.f(vfbVar.c).k(332, vfbVar, Boolean.FALSE);
                return;
            case 1:
                vfbVar.z = false;
                return;
            case 2:
                vfbVar.k.clear();
                vfbVar.d(true);
                return;
            default:
                sv7.f(vfbVar.c).k(332, vfbVar);
                return;
        }
    }
}
