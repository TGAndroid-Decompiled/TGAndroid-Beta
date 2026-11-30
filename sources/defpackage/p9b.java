package defpackage;
public final class p9b implements Runnable {
    public final byte a;
    public final s9b b;

    public p9b(s9b s9bVar, byte b) {
        this.a = b;
        this.b = s9bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        s9b s9bVar = this.b;
        switch (b) {
            case 0:
                s9bVar.u = false;
                s9bVar.w = true;
                lq7.f(s9bVar.c).k(330, s9bVar, Boolean.FALSE);
                return;
            case 1:
                s9bVar.z = false;
                return;
            case 2:
                s9bVar.k.clear();
                s9bVar.d(true);
                return;
            default:
                lq7.f(s9bVar.c).k(330, s9bVar);
                return;
        }
    }
}
