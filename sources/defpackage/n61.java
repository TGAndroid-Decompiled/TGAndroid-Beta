package defpackage;
public final class n61 implements Runnable {
    public final byte a;
    public final p61 b;
    public final o61 c;

    public n61(p61 p61Var, o61 o61Var, byte b) {
        this.a = b;
        this.b = p61Var;
        this.c = o61Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        o61 o61Var = this.c;
        p61 p61Var = this.b;
        switch (b) {
            case 0:
                p61Var.a.post(new n61(p61Var, o61Var, (byte) 1));
                return;
            default:
                p61Var.f0 = false;
                z92 z92Var = p61Var.a;
                z92Var.getMessageObject().N0 = true;
                o61Var.f.clear();
                z92Var.invalidate();
                return;
        }
    }
}
