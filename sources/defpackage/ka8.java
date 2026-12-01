package defpackage;
public final class ka8 implements Runnable {
    public final byte a;
    public final zeb b;

    public ka8(zeb zebVar, byte b) {
        this.a = b;
        this.b = zebVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zeb zebVar = this.b;
        switch (b) {
            case 0:
                zebVar.dismiss();
                return;
            case 1:
                zebVar.dismiss();
                return;
            default:
                zebVar.onBackPressed();
                return;
        }
    }
}
