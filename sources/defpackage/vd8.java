package defpackage;
public final class vd8 implements Runnable {
    public final byte a;
    public final kib b;

    public vd8(kib kibVar, byte b) {
        this.a = b;
        this.b = kibVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kib kibVar = this.b;
        switch (b) {
            case 0:
                kibVar.dismiss();
                return;
            case 1:
                kibVar.dismiss();
                return;
            default:
                kibVar.onBackPressed();
                return;
        }
    }
}
