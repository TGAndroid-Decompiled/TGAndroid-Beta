package defpackage;
public final class ll8 implements Runnable {
    public final byte a;
    public final urb b;

    public ll8(urb urbVar, byte b) {
        this.a = b;
        this.b = urbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        urb urbVar = this.b;
        switch (b) {
            case 0:
                urbVar.dismiss();
                return;
            case 1:
                urbVar.dismiss();
                return;
            default:
                urbVar.onBackPressed();
                return;
        }
    }
}
