package defpackage;
public final class ve8 implements Runnable {
    public final byte a;
    public final dkb b;

    public ve8(dkb dkbVar, byte b) {
        this.a = b;
        this.b = dkbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dkb dkbVar = this.b;
        switch (b) {
            case 0:
                dkbVar.dismiss();
                return;
            case 1:
                dkbVar.dismiss();
                return;
            default:
                dkbVar.onBackPressed();
                return;
        }
    }
}
