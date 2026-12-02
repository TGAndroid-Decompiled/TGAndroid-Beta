package defpackage;
public final class nc implements Runnable {
    public final byte a;
    public final oc b;

    public nc(oc ocVar, byte b) {
        this.a = b;
        this.b = ocVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        oc ocVar = this.b;
        switch (b) {
            case 0:
                ocVar.invalidateSelf();
                return;
            case 1:
            default:
                ocVar.a();
                return;
        }
    }
}
