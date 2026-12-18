package defpackage;
public final class mk0 implements Runnable {
    public final byte a;
    public final int b;
    public final CharSequence c;
    public final wk0 d;

    public mk0(wk0 wk0Var, int i, CharSequence charSequence, byte b) {
        this.a = b;
        this.d = wk0Var;
        this.b = i;
        this.c = charSequence;
    }

    @Override
    public final void run() {
        byte b = this.a;
        CharSequence charSequence = this.c;
        int i = this.b;
        wk0 wk0Var = this.d;
        switch (b) {
            case 0:
                hl0 hl0Var = wk0Var.p0;
                wee weeVar = hl0Var.c;
                wee weeVar2 = weeVar;
                if (weeVar == null) {
                    ?? obj = new Object();
                    hl0Var.c = obj;
                    weeVar2 = obj;
                }
                weeVar2.a(i, charSequence);
                return;
            default:
                wk0Var.U(i, charSequence);
                return;
        }
    }
}
