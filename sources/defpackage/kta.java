package defpackage;
public final class kta implements Runnable {
    public final byte a;
    public final hua b;

    public kta(hua huaVar, byte b) {
        this.a = b;
        this.b = huaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hua huaVar = this.b;
        switch (b) {
            case 0:
                huaVar.setVisibility(8);
                return;
            default:
                huaVar.setVisibility(8);
                return;
        }
    }
}
