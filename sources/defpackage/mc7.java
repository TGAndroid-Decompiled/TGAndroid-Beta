package defpackage;
public final class mc7 implements Runnable {
    public final byte a;
    public final bd7 b;

    public mc7(bd7 bd7Var, byte b) {
        this.a = b;
        this.b = bd7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bd7 bd7Var = this.b;
        switch (b) {
            case 0:
                bd7Var.l();
                return;
            case 1:
                bd7Var.getClass();
                bza.f(false);
                bza bzaVar = bd7Var.i0;
                if (bzaVar != null) {
                    bzaVar.b(bd7Var.F);
                }
                bm.f3(new mc7(bd7Var, (byte) 0));
                return;
            case 2:
                bza.f(false);
                bza bzaVar2 = bd7Var.i0;
                if (bzaVar2 != null) {
                    bzaVar2.b(bd7Var.F);
                }
                bm.f3(new mc7(bd7Var, (byte) 3));
                return;
            default:
                bd7Var.k();
                return;
        }
    }
}
