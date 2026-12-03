package defpackage;
public final class ab8 implements Runnable {
    public final byte a;
    public final sfb b;

    public ab8(sfb sfbVar, byte b) {
        this.a = b;
        this.b = sfbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sfb sfbVar = this.b;
        switch (b) {
            case 0:
                sfbVar.dismiss();
                return;
            case 1:
                sfbVar.dismiss();
                return;
            default:
                sfbVar.onBackPressed();
                return;
        }
    }
}
