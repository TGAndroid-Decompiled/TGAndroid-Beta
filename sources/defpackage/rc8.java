package defpackage;
public final class rc8 implements Runnable {
    public final byte a;
    public final ohb b;

    public rc8(ohb ohbVar, byte b) {
        this.a = b;
        this.b = ohbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ohb ohbVar = this.b;
        switch (b) {
            case 0:
                ohbVar.dismiss();
                return;
            case 1:
                ohbVar.dismiss();
                return;
            default:
                ohbVar.onBackPressed();
                return;
        }
    }
}
