package defpackage;
public final class gyb implements Runnable {
    public final byte a;
    public final oyb b;

    public gyb(oyb oybVar, byte b) {
        this.a = b;
        this.b = oybVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        oyb oybVar = this.b;
        switch (b) {
            case 0:
                oybVar.b(false);
                return;
            case 1:
                oybVar.c();
                return;
            default:
                oybVar.b(false);
                return;
        }
    }
}
