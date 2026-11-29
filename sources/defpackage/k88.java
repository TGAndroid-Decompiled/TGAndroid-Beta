package defpackage;
public final class k88 implements Runnable {
    public final byte a;
    public final wcb b;

    public k88(wcb wcbVar, byte b) {
        this.a = b;
        this.b = wcbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wcb wcbVar = this.b;
        switch (b) {
            case 0:
                wcbVar.dismiss();
                return;
            case 1:
                wcbVar.dismiss();
                return;
            default:
                wcbVar.onBackPressed();
                return;
        }
    }
}
