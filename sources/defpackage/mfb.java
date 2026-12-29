package defpackage;
public final class mfb implements Runnable {
    public final byte a;
    public final pfb b;

    public mfb(pfb pfbVar, byte b) {
        this.a = b;
        this.b = pfbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pfb pfbVar = this.b;
        switch (b) {
            case 0:
                pfbVar.u = false;
                pfbVar.w = true;
                ex7.f(pfbVar.c).k(336, pfbVar, Boolean.FALSE);
                return;
            case 1:
                pfbVar.z = false;
                return;
            case 2:
                pfbVar.k.clear();
                pfbVar.d(true);
                return;
            default:
                ex7.f(pfbVar.c).k(336, pfbVar);
                return;
        }
    }
}
