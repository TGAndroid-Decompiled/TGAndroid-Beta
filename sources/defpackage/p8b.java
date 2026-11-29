package defpackage;
public final class p8b implements Runnable {
    public final byte a;
    public final s8b b;

    public p8b(s8b s8bVar, byte b) {
        this.a = b;
        this.b = s8bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        s8b s8bVar = this.b;
        switch (b) {
            case 0:
                s8bVar.u = false;
                s8bVar.w = true;
                op7.f(s8bVar.c).k(330, s8bVar, Boolean.FALSE);
                return;
            case 1:
                s8bVar.z = false;
                return;
            case 2:
                s8bVar.k.clear();
                s8bVar.d(true);
                return;
            default:
                op7.f(s8bVar.c).k(330, s8bVar);
                return;
        }
    }
}
