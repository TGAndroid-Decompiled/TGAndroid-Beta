package defpackage;
public final class qab implements Runnable {
    public final byte a;
    public final tab b;

    public qab(tab tabVar, byte b) {
        this.a = b;
        this.b = tabVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tab tabVar = this.b;
        switch (b) {
            case 0:
                tabVar.u = false;
                tabVar.w = true;
                kr7.f(tabVar.c).k(330, tabVar, Boolean.FALSE);
                return;
            case 1:
                tabVar.z = false;
                return;
            case 2:
                tabVar.k.clear();
                tabVar.d(true);
                return;
            default:
                kr7.f(tabVar.c).k(330, tabVar);
                return;
        }
    }
}
