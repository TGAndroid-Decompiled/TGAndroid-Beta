package defpackage;
public final class h08 implements Runnable {
    public final byte a;
    public final vfb b;

    public h08(vfb vfbVar, byte b) {
        this.a = b;
        this.b = vfbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vfb vfbVar = this.b;
        switch (b) {
            case 0:
                x08 x08Var = vfbVar.e2;
                if (x08Var != null) {
                    x08Var.D0();
                    return;
                }
                return;
            default:
                vfbVar.u2.q1.setVisibility(8);
                return;
        }
    }
}
