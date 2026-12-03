package defpackage;
public final class rd4 implements Runnable {
    public final byte a;
    public final zd4 b;
    public final int c;

    public rd4(zd4 zd4Var, int i, byte b) {
        this.a = b;
        this.b = zd4Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        zd4 zd4Var = this.b;
        switch (b) {
            case 0:
                ne4 ne4Var = zd4Var.g0;
                if (ne4Var != null) {
                    ne4Var.b(zd4Var, i);
                }
                zd4Var.g();
                return;
            case 1:
                zd4Var.F0.add(Integer.valueOf(i));
                return;
            case 2:
                zd4Var.F0.remove(Integer.valueOf(i));
                return;
            default:
                zd4Var.F0.remove(Integer.valueOf(i));
                return;
        }
    }
}
