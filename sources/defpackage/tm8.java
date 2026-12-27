package defpackage;
public final class tm8 implements Runnable {
    public final byte a;
    public final ptb b;

    public tm8(ptb ptbVar, byte b) {
        this.a = b;
        this.b = ptbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ptb ptbVar = this.b;
        switch (b) {
            case 0:
                ptbVar.dismiss();
                return;
            case 1:
                ptbVar.dismiss();
                return;
            default:
                ptbVar.onBackPressed();
                return;
        }
    }
}
