package defpackage;
public final class rj0 implements Runnable {
    public final byte a;
    public final int b;
    public final CharSequence c;
    public final bk0 d;

    public rj0(bk0 bk0Var, int i, CharSequence charSequence, byte b) {
        this.a = b;
        this.d = bk0Var;
        this.b = i;
        this.c = charSequence;
    }

    @Override
    public final void run() {
        byte b = this.a;
        CharSequence charSequence = this.c;
        int i = this.b;
        bk0 bk0Var = this.d;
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
                fwdVar2.a(i, charSequence);
                return;
            default:
                bk0Var.U(i, charSequence);
                return;
        }
    }
}
