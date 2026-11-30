package defpackage;
public final class g98 implements Runnable {
    public final byte a;
    public final udb b;

    public g98(udb udbVar, byte b) {
        this.a = b;
        this.b = udbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        udb udbVar = this.b;
        switch (b) {
            case 0:
                udbVar.dismiss();
                return;
            case 1:
                udbVar.dismiss();
                return;
            default:
                udbVar.onBackPressed();
                return;
        }
    }
}
