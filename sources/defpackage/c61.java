package defpackage;
public final class c61 implements Runnable {
    public final byte a;
    public final e61 b;
    public final d61 c;

    public c61(e61 e61Var, d61 d61Var, byte b) {
        this.a = b;
        this.b = e61Var;
        this.c = d61Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        d61 d61Var = this.c;
        e61 e61Var = this.b;
        switch (b) {
            case 0:
                e61Var.a.post(new c61(e61Var, d61Var, (byte) 1));
                return;
            default:
                e61Var.f0 = false;
                da2 da2Var = e61Var.a;
                da2Var.getMessageObject().N0 = true;
                d61Var.f.clear();
                da2Var.invalidate();
                return;
        }
    }
}
