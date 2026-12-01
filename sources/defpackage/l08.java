package defpackage;
public final class l08 implements Runnable {
    public final byte a;
    public final zfb b;

    public l08(zfb zfbVar, byte b) {
        this.a = b;
        this.b = zfbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zfb zfbVar = this.b;
        switch (b) {
            case 0:
                b18 b18Var = zfbVar.e2;
                if (b18Var != null) {
                    b18Var.D0();
                    return;
                }
                return;
            default:
                zfbVar.u2.q1.setVisibility(8);
                return;
        }
    }
}
