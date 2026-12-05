package defpackage;
public final class kc8 implements Runnable {
    public final byte a;
    public final fhb b;

    public kc8(fhb fhbVar, byte b) {
        this.a = b;
        this.b = fhbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fhb fhbVar = this.b;
        switch (b) {
            case 0:
                fhbVar.dismiss();
                return;
            case 1:
                fhbVar.dismiss();
                return;
            default:
                fhbVar.onBackPressed();
                return;
        }
    }
}
