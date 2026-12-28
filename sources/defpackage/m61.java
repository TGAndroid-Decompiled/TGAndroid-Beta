package defpackage;
public final class m61 implements Runnable {
    public final byte a;
    public final o61 b;
    public final n61 c;

    public m61(o61 o61Var, n61 n61Var, byte b) {
        this.a = b;
        this.b = o61Var;
        this.c = n61Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        n61 n61Var = this.c;
        o61 o61Var = this.b;
        switch (b) {
            case 0:
                o61Var.a.post(new m61(o61Var, n61Var, (byte) 1));
                return;
            default:
                o61Var.f0 = false;
                y92 y92Var = o61Var.a;
                y92Var.getMessageObject().N0 = true;
                n61Var.f.clear();
                y92Var.invalidate();
                return;
        }
    }
}
