package defpackage;
public final class c55 implements Runnable {
    public final byte a;
    public final z04 b;
    public final int c;

    public c55(z04 z04Var, int i, byte b) {
        this.a = b;
        this.b = z04Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        z04 z04Var = this.b;
        switch (b) {
            case 0:
                p17 p17Var = ((e55) ((wo3) z04Var.f).d).d;
                if (p17Var != null) {
                    p17Var.j(i);
                    return;
                }
                return;
            default:
                p17 p17Var2 = ((e55) ((wo3) z04Var.f).d).d;
                if (p17Var2 != null) {
                    p17Var2.k(i);
                    return;
                }
                return;
        }
    }
}
