package defpackage;
public final class paa implements Runnable {
    public final byte a;
    public final waa b;

    public paa(waa waaVar, byte b) {
        this.a = b;
        this.b = waaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        waa waaVar = this.b;
        switch (b) {
            case 0:
                waaVar.Z0(true);
                return;
            case 1:
                waaVar.e1(true, false);
                return;
            case 2:
                waaVar.U0();
                return;
            case 3:
                waaVar.e1(true, false);
                return;
            case 4:
                waaVar.e1(true, false);
                return;
            case 5:
                waaVar.e1(true, false);
                return;
            case 6:
                waaVar.Y1.clear();
                waaVar.Z1.clear();
                waaVar.dismiss();
                return;
            default:
                waaVar.dismiss();
                return;
        }
    }
}
