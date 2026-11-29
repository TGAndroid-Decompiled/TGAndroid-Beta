package defpackage;
public final class sj0 implements Runnable {
    public final byte a;
    public final bk0 b;

    public sj0(bk0 bk0Var, byte b) {
        this.a = b;
        this.b = bk0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bk0 bk0Var = this.b;
        switch (b) {
            case 0:
                mk0 mk0Var = bk0Var.m0;
                fwd fwdVar = mk0Var.c;
                fwd fwdVar2 = fwdVar;
                if (fwdVar == null) {
                    ?? obj = new Object();
                    mk0Var.c = obj;
                    fwdVar2 = obj;
                }
                fwdVar2.b();
                return;
            default:
                bk0Var.m0.u = false;
                return;
        }
    }
}
