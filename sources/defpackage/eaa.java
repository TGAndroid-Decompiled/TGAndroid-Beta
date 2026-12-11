package defpackage;
public final class eaa implements Runnable {
    public final byte a;
    public final jaa b;

    public eaa(jaa jaaVar, byte b) {
        this.a = b;
        this.b = jaaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jaa jaaVar = this.b;
        switch (b) {
            case 0:
                jaaVar.Y0(true);
                return;
            case 1:
                jaaVar.d1(true, false);
                return;
            case 2:
                jaaVar.T0();
                return;
            case 3:
                jaaVar.d1(true, false);
                return;
            case 4:
                jaaVar.d1(true, false);
                return;
            case 5:
                jaaVar.d1(true, false);
                return;
            case 6:
                jaaVar.V1.clear();
                jaaVar.W1.clear();
                jaaVar.dismiss();
                return;
            default:
                jaaVar.dismiss();
                return;
        }
    }
}
