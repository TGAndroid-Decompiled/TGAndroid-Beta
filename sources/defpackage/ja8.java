package defpackage;
public final class ja8 implements Runnable {
    public final byte a;
    public final yeb b;

    public ja8(yeb yebVar, byte b) {
        this.a = b;
        this.b = yebVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yeb yebVar = this.b;
        switch (b) {
            case 0:
                yebVar.dismiss();
                return;
            case 1:
                yebVar.dismiss();
                return;
            default:
                yebVar.onBackPressed();
                return;
        }
    }
}
