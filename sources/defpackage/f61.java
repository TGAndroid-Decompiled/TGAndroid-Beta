package defpackage;
public final class f61 implements Runnable {
    public final byte a;
    public final h61 b;
    public final g61 c;

    public f61(h61 h61Var, g61 g61Var, byte b) {
        this.a = b;
        this.b = h61Var;
        this.c = g61Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        g61 g61Var = this.c;
        h61 h61Var = this.b;
        switch (b) {
            case 0:
                h61Var.a.post(new f61(h61Var, g61Var, (byte) 1));
                return;
            default:
                h61Var.f0 = false;
                ea2 ea2Var = h61Var.a;
                ea2Var.getMessageObject().N0 = true;
                g61Var.f.clear();
                ea2Var.invalidate();
                return;
        }
    }
}
