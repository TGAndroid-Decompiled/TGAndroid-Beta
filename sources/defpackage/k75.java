package defpackage;
public final class k75 implements Runnable {
    public final byte a;
    public final h24 b;
    public final int c;

    public k75(h24 h24Var, int i, byte b) {
        this.a = b;
        this.b = h24Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        h24 h24Var = this.b;
        switch (b) {
            case 0:
                o27 o27Var = ((m75) ((bl2) h24Var.f).d).d;
                if (o27Var != null) {
                    o27Var.j(i);
                    return;
                }
                return;
            default:
                o27 o27Var2 = ((m75) ((bl2) h24Var.f).d).d;
                if (o27Var2 != null) {
                    o27Var2.k(i);
                    return;
                }
                return;
        }
    }
}
