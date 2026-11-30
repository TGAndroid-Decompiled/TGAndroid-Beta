package defpackage;
public final class i8b implements Runnable {
    public final byte a;
    public final l8b b;

    public i8b(l8b l8bVar, byte b) {
        this.a = b;
        this.b = l8bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        l8b l8bVar = this.b;
        switch (b) {
            case 0:
                l8bVar.u = false;
                l8bVar.w = true;
                ep7.f(l8bVar.c).k(330, l8bVar, Boolean.FALSE);
                return;
            case 1:
                l8bVar.z = false;
                return;
            case 2:
                l8bVar.k.clear();
                l8bVar.d(true);
                return;
            default:
                ep7.f(l8bVar.c).k(330, l8bVar);
                return;
        }
    }
}
