package defpackage;
public final class pj0 implements Runnable {
    public final byte a;
    public final int b;
    public final CharSequence c;
    public final zj0 d;

    public pj0(zj0 zj0Var, int i, CharSequence charSequence, byte b) {
        this.a = b;
        this.d = zj0Var;
        this.b = i;
        this.c = charSequence;
    }

    @Override
    public final void run() {
        byte b = this.a;
        CharSequence charSequence = this.c;
        int i = this.b;
        zj0 zj0Var = this.d;
        switch (b) {
            case 0:
                kk0 kk0Var = zj0Var.m0;
                wzd wzdVar = kk0Var.c;
                wzd wzdVar2 = wzdVar;
                if (wzdVar == null) {
                    ?? obj = new Object();
                    kk0Var.c = obj;
                    wzdVar2 = obj;
                }
                wzdVar2.a(i, charSequence);
                return;
            default:
                zj0Var.U(i, charSequence);
                return;
        }
    }
}
