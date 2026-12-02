package defpackage;
public final class sd4 implements Runnable {
    public final byte a;
    public final ae4 b;
    public final int c;

    public sd4(ae4 ae4Var, int i, byte b) {
        this.a = b;
        this.b = ae4Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ae4 ae4Var = this.b;
        switch (b) {
            case 0:
                oe4 oe4Var = ae4Var.g0;
                if (oe4Var != null) {
                    oe4Var.b(ae4Var, i);
                }
                ae4Var.g();
                return;
            case 1:
                ae4Var.F0.add(Integer.valueOf(i));
                return;
            case 2:
                ae4Var.F0.remove(Integer.valueOf(i));
                return;
            default:
                ae4Var.F0.remove(Integer.valueOf(i));
                return;
        }
    }
}
