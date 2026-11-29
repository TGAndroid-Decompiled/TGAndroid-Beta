package defpackage;
public final class rua implements Runnable {
    public final byte a;
    public final sxa b;
    public final ay4 c;

    public rua(sxa sxaVar, ay4 ay4Var, byte b) {
        this.a = b;
        this.b = sxaVar;
        this.c = ay4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ay4 ay4Var = this.c;
        sxa sxaVar = this.b;
        switch (b) {
            case 0:
                if (ay4Var != null) {
                    ay4Var.dismiss();
                    sxaVar.O0 = true;
                }
                sxaVar.dismiss();
                return;
            default:
                if (ay4Var != null) {
                    ay4Var.dismiss();
                    sxaVar.O0 = true;
                }
                sxaVar.dismiss();
                return;
        }
    }
}
