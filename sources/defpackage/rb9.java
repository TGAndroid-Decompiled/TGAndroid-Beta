package defpackage;
public final class rb9 implements Runnable {
    public final byte a;
    public final sp0 b;
    public final hb9 c;

    public rb9(sp0 sp0Var, hb9 hb9Var, byte b) {
        this.a = b;
        this.b = sp0Var;
        this.c = hb9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hb9 hb9Var = this.c;
        sp0 sp0Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new rb9(sp0Var, hb9Var, (byte) 1));
                return;
            default:
                sp0Var.removeView(hb9Var);
                return;
        }
    }
}
