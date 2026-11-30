package defpackage;
public final class iua implements Runnable {
    public final byte a;
    public final kxa b;
    public final ex4 c;

    public iua(kxa kxaVar, ex4 ex4Var, byte b) {
        this.a = b;
        this.b = kxaVar;
        this.c = ex4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ex4 ex4Var = this.c;
        kxa kxaVar = this.b;
        switch (b) {
            case 0:
                if (ex4Var != null) {
                    ex4Var.dismiss();
                    kxaVar.O0 = true;
                }
                kxaVar.dismiss();
                return;
            default:
                if (ex4Var != null) {
                    ex4Var.dismiss();
                    kxaVar.O0 = true;
                }
                kxaVar.dismiss();
                return;
        }
    }
}
