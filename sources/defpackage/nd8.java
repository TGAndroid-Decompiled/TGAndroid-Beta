package defpackage;
public final class nd8 implements Runnable {
    public final byte a;
    public final eib b;

    public nd8(eib eibVar, byte b) {
        this.a = b;
        this.b = eibVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        eib eibVar = this.b;
        switch (b) {
            case 0:
                eibVar.dismiss();
                return;
            case 1:
                eibVar.dismiss();
                return;
            default:
                eibVar.onBackPressed();
                return;
        }
    }
}
