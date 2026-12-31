package defpackage;
public final class b61 implements Runnable {
    public final byte a;
    public final d61 b;
    public final c61 c;

    public b61(d61 d61Var, c61 c61Var, byte b) {
        this.a = b;
        this.b = d61Var;
        this.c = c61Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        c61 c61Var = this.c;
        d61 d61Var = this.b;
        switch (b) {
            case 0:
                d61Var.a.post(new b61(d61Var, c61Var, (byte) 1));
                return;
            default:
                d61Var.f0 = false;
                s82 s82Var = d61Var.a;
                s82Var.getMessageObject().N0 = true;
                c61Var.f.clear();
                s82Var.invalidate();
                return;
        }
    }
}
