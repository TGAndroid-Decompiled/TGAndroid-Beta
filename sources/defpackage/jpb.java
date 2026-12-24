package defpackage;
public final class jpb implements Runnable {
    public final byte a;
    public final mpb b;

    public jpb(mpb mpbVar, byte b) {
        this.a = b;
        this.b = mpbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mpb mpbVar = this.b;
        switch (b) {
            case 0:
                mpbVar.u = false;
                mpbVar.w = true;
                j38.f(mpbVar.c).k(336, mpbVar, Boolean.FALSE);
                return;
            case 1:
                mpbVar.z = false;
                return;
            case 2:
                mpbVar.k.clear();
                mpbVar.d(true);
                return;
            default:
                j38.f(mpbVar.c).k(336, mpbVar);
                return;
        }
    }
}
