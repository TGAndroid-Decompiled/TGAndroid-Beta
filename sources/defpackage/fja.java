package defpackage;
public final class fja implements Runnable {
    public final byte a;
    public final gja b;

    public fja(gja gjaVar, byte b) {
        this.a = b;
        this.b = gjaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gja gjaVar = this.b;
        switch (b) {
            case 0:
                gjaVar.dismiss();
                return;
            default:
                gjaVar.b();
                return;
        }
    }
}
