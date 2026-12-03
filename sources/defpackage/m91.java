package defpackage;
public final class m91 implements Runnable {
    public final byte a;
    public final ja1 b;

    public m91(ja1 ja1Var, byte b) {
        this.a = b;
        this.b = ja1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ja1 ja1Var = this.b;
        switch (b) {
            case 0:
                ja1Var.l0(false);
                return;
            default:
                ja1Var.c0();
                return;
        }
    }
}
