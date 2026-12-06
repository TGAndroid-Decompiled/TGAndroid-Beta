package defpackage;
public final class vbb implements Runnable {
    public final byte a;
    public final icb b;

    public vbb(icb icbVar, byte b) {
        this.a = b;
        this.b = icbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        icb icbVar = this.b;
        switch (b) {
            case 0:
                icbVar.j1.f();
                return;
            case 1:
                icbVar.j1.f();
                return;
            case 2:
                icbVar.dismiss();
                yw6.d0(icbVar.a).i2(icbVar.getContext(), icbVar.I1, 1, icbVar.B1, false, false);
                return;
            case 3:
                qh7.s1(icbVar.a).I3("stickers", icbVar.B1, 1, null);
                return;
            default:
                icbVar.dismiss();
                yw6.d0(icbVar.a).i2(icbVar.getContext(), icbVar.I1, 1, icbVar.B1, false, false);
                return;
        }
    }
}
