package defpackage;
public final class nja implements Runnable {
    public final byte a;
    public final oja b;

    public nja(oja ojaVar, byte b) {
        this.a = b;
        this.b = ojaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        oja ojaVar = this.b;
        switch (b) {
            case 0:
                ojaVar.dismiss();
                return;
            default:
                ojaVar.b();
                return;
        }
    }
}
