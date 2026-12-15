package defpackage;
public final class te8 implements Runnable {
    public final byte a;
    public final bkb b;

    public te8(bkb bkbVar, byte b) {
        this.a = b;
        this.b = bkbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bkb bkbVar = this.b;
        switch (b) {
            case 0:
                bkbVar.dismiss();
                return;
            case 1:
                bkbVar.dismiss();
                return;
            default:
                bkbVar.onBackPressed();
                return;
        }
    }
}
