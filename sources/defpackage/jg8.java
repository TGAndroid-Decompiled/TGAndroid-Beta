package defpackage;
public final class jg8 implements Runnable {
    public final byte a;
    public final bmb b;

    public jg8(bmb bmbVar, byte b) {
        this.a = b;
        this.b = bmbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bmb bmbVar = this.b;
        switch (b) {
            case 0:
                bmbVar.dismiss();
                return;
            case 1:
                bmbVar.dismiss();
                return;
            default:
                bmbVar.onBackPressed();
                return;
        }
    }
}
