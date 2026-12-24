package defpackage;
public final class agb implements Runnable {
    public final byte a;
    public final ngb b;

    public agb(ngb ngbVar, byte b) {
        this.a = b;
        this.b = ngbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ngb ngbVar = this.b;
        switch (b) {
            case 0:
                ngbVar.j1.f();
                return;
            case 1:
                ngbVar.j1.f();
                return;
            case 2:
                ngbVar.dismiss();
                uz6.e0(ngbVar.a).j2(ngbVar.getContext(), ngbVar.I1, 1, ngbVar.B1, false, false);
                return;
            case 3:
                pk7.u1(ngbVar.a).K3("stickers", ngbVar.B1, 1, null);
                return;
            default:
                ngbVar.dismiss();
                uz6.e0(ngbVar.a).j2(ngbVar.getContext(), ngbVar.I1, 1, ngbVar.B1, false, false);
                return;
        }
    }
}
