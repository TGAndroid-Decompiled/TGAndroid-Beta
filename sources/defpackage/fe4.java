package defpackage;
public final class fe4 implements Runnable {
    public final byte a;
    public final ne4 b;
    public final int c;

    public fe4(ne4 ne4Var, int i, byte b) {
        this.a = b;
        this.b = ne4Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ne4 ne4Var = this.b;
        switch (b) {
            case 0:
                bf4 bf4Var = ne4Var.g0;
                if (bf4Var != null) {
                    bf4Var.b(ne4Var, i);
                }
                ne4Var.g();
                return;
            case 1:
                ne4Var.F0.add(Integer.valueOf(i));
                return;
            case 2:
                ne4Var.F0.remove(Integer.valueOf(i));
                return;
            default:
                ne4Var.F0.remove(Integer.valueOf(i));
                return;
        }
    }
}
