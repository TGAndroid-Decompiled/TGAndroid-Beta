package defpackage;
public final class tab implements Runnable {
    public final byte a;
    public final wab b;

    public tab(wab wabVar, byte b) {
        this.a = b;
        this.b = wabVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wab wabVar = this.b;
        switch (b) {
            case 0:
                wabVar.u = false;
                wabVar.w = true;
                nr7.f(wabVar.c).k(330, wabVar, Boolean.FALSE);
                return;
            case 1:
                wabVar.z = false;
                return;
            case 2:
                wabVar.k.clear();
                wabVar.d(true);
                return;
            default:
                nr7.f(wabVar.c).k(330, wabVar);
                return;
        }
    }
}
