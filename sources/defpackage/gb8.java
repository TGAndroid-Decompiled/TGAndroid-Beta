package defpackage;
public final class gb8 implements Runnable {
    public final byte a;
    public final vsb b;

    public gb8(vsb vsbVar, byte b) {
        this.a = b;
        this.b = vsbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vsb vsbVar = this.b;
        switch (b) {
            case 0:
                xb8 xb8Var = vsbVar.S1;
                if (xb8Var != null) {
                    xb8Var.D0();
                    return;
                }
                return;
            default:
                vsbVar.i2.t1.setVisibility(8);
                return;
        }
    }
}
