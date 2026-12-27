package defpackage;
public final class cpb implements Runnable {
    public final byte a;
    public final fpb b;

    public cpb(fpb fpbVar, byte b) {
        this.a = b;
        this.b = fpbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fpb fpbVar = this.b;
        switch (b) {
            case 0:
                fpbVar.u = false;
                fpbVar.w = true;
                e38.f(fpbVar.c).k(336, fpbVar, Boolean.FALSE);
                return;
            case 1:
                fpbVar.z = false;
                return;
            case 2:
                fpbVar.k.clear();
                fpbVar.d(true);
                return;
            default:
                e38.f(fpbVar.c).k(336, fpbVar);
                return;
        }
    }
}
