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
                mhe mheVar = hm0Var.c;
                mhe mheVar2 = mheVar;
                if (mheVar == null) {
                    ?? obj = new Object();
                    hm0Var.c = obj;
                    mheVar2 = obj;
                }
                mheVar2.a(i, charSequence);
                return;
            default:
                wl0Var.U(i, charSequence);
                return;
        }
    }
}
