package defpackage;
public final class uwa implements Runnable {
    public final byte a;
    public final wza b;
    public final wy4 c;

    public uwa(wza wzaVar, wy4 wy4Var, byte b) {
        this.a = b;
        this.b = wzaVar;
        this.c = wy4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wy4 wy4Var = this.c;
        wza wzaVar = this.b;
        switch (b) {
            case 0:
                if (wy4Var != null) {
                    wy4Var.dismiss();
                    wzaVar.M0 = true;
                }
                wzaVar.dismiss();
                return;
            default:
                if (wy4Var != null) {
                    wy4Var.dismiss();
                    wzaVar.M0 = true;
                }
                wzaVar.dismiss();
                return;
        }
    }
}
