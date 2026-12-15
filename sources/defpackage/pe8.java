package defpackage;
public final class pe8 implements Runnable {
    public final byte a;
    public final rjb b;

    public pe8(rjb rjbVar, byte b) {
        this.a = b;
        this.b = rjbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rjb rjbVar = this.b;
        switch (b) {
            case 0:
                rjbVar.dismiss();
                return;
            case 1:
                rjbVar.dismiss();
                return;
            default:
                rjbVar.onBackPressed();
                return;
        }
    }
}
