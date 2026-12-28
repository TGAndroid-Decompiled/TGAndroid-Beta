package defpackage;
public final class pe8 implements Runnable {
    public final byte a;
    public final cib b;

    public pe8(cib cibVar, byte b) {
        this.a = b;
        this.b = cibVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cib cibVar = this.b;
        switch (b) {
            case 0:
                cibVar.dismiss();
                return;
            case 1:
                cibVar.dismiss();
                return;
            default:
                cibVar.onBackPressed();
                return;
        }
    }
}
