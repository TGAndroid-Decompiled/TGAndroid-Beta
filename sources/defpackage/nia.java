package defpackage;
public final class nia implements Runnable {
    public final byte a;
    public final oia b;

    public nia(oia oiaVar, byte b) {
        this.a = b;
        this.b = oiaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        oia oiaVar = this.b;
        switch (b) {
            case 0:
                oiaVar.dismiss();
                return;
            default:
                oiaVar.b();
                return;
        }
    }
}
