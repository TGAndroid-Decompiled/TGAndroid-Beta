package defpackage;
public final class ml0 implements Runnable {
    public final byte a;
    public final int b;
    public final CharSequence c;
    public final wl0 d;

    public ml0(wl0 wl0Var, int i, CharSequence charSequence, byte b) {
        this.a = b;
        this.d = wl0Var;
        this.b = i;
        this.c = charSequence;
    }

    @Override
    public final void run() {
        byte b = this.a;
        CharSequence charSequence = this.c;
        int i = this.b;
        wl0 wl0Var = this.d;
        switch (b) {
            case 0:
                hm0 hm0Var = wl0Var.p0;
                gge ggeVar = hm0Var.c;
                gge ggeVar2 = ggeVar;
                if (ggeVar == null) {
                    ?? obj = new Object();
                    hm0Var.c = obj;
                    ggeVar2 = obj;
                }
                ggeVar2.a(i, charSequence);
                return;
            default:
                wl0Var.U(i, charSequence);
                return;
        }
    }
}
