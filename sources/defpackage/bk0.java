package defpackage;
public final class bk0 implements Runnable {
    public final byte a;
    public final int b;
    public final CharSequence c;
    public final lk0 d;

    public bk0(lk0 lk0Var, int i, CharSequence charSequence, byte b) {
        this.a = b;
        this.d = lk0Var;
        this.b = i;
        this.c = charSequence;
    }

    @Override
    public final void run() {
        byte b = this.a;
        CharSequence charSequence = this.c;
        int i = this.b;
        lk0 lk0Var = this.d;
        switch (b) {
            case 0:
                wk0 wk0Var = lk0Var.m0;
                c2e c2eVar = wk0Var.c;
                c2e c2eVar2 = c2eVar;
                if (c2eVar == null) {
                    ?? obj = new Object();
                    wk0Var.c = obj;
                    c2eVar2 = obj;
                }
                c2eVar2.a(i, charSequence);
                return;
            default:
                lk0Var.U(i, charSequence);
                return;
        }
    }
}
