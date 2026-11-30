package defpackage;
public final class c69 implements Runnable {
    public final byte a;
    public final jo0 b;
    public final s59 c;

    public c69(jo0 jo0Var, s59 s59Var, byte b) {
        this.a = b;
        this.b = jo0Var;
        this.c = s59Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        s59 s59Var = this.c;
        jo0 jo0Var = this.b;
        switch (b) {
            case 0:
                hl.d3(new c69(jo0Var, s59Var, (byte) 1));
                return;
            default:
                jo0Var.removeView(s59Var);
                return;
        }
    }
}
