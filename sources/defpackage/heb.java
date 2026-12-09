package defpackage;
public final class heb implements Runnable {
    public final byte a;
    public final keb b;

    public heb(keb kebVar, byte b) {
        this.a = b;
        this.b = kebVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        keb kebVar = this.b;
        switch (b) {
            case 0:
                kebVar.u = false;
                kebVar.w = true;
                dv7.f(kebVar.c).k(332, kebVar, Boolean.FALSE);
                return;
            case 1:
                kebVar.z = false;
                return;
            case 2:
                kebVar.k.clear();
                kebVar.d(true);
                return;
            default:
                dv7.f(kebVar.c).k(332, kebVar);
                return;
        }
    }
}
