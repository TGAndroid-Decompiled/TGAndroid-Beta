package defpackage;
public final class gba implements Runnable {
    public final byte a;
    public final hba b;

    public gba(hba hbaVar, byte b) {
        this.a = b;
        this.b = hbaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hba hbaVar = this.b;
        switch (b) {
            case 0:
                hbaVar.dismiss();
                return;
            default:
                hbaVar.b();
                return;
        }
    }
}
