package defpackage;
public final class cj0 implements Runnable {
    public final byte a;
    public final int b;
    public final CharSequence c;
    public final mj0 d;

    public cj0(mj0 mj0Var, int i, CharSequence charSequence, byte b) {
        this.a = b;
        this.d = mj0Var;
        this.b = i;
        this.c = charSequence;
    }

    @Override
    public final void run() {
        byte b = this.a;
        CharSequence charSequence = this.c;
        int i = this.b;
        mj0 mj0Var = this.d;
        switch (b) {
            case 0:
                xj0 xj0Var = mj0Var.m0;
                syd sydVar = xj0Var.c;
                syd sydVar2 = sydVar;
                if (sydVar == null) {
                    ?? obj = new Object();
                    xj0Var.c = obj;
                    sydVar2 = obj;
                }
                sydVar2.a(i, charSequence);
                return;
            default:
                mj0Var.U(i, charSequence);
                return;
        }
    }
}
