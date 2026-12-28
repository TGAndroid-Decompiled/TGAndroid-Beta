package defpackage;
public final class rf4 implements Runnable {
    public final byte a;
    public final zf4 b;
    public final int c;

    public rf4(zf4 zf4Var, int i, byte b) {
        this.a = b;
        this.b = zf4Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        zf4 zf4Var = this.b;
        switch (b) {
            case 0:
                mg4 mg4Var = zf4Var.f0;
                if (mg4Var != null) {
                    mg4Var.b(zf4Var, i);
                }
                zf4Var.i();
                return;
            case 1:
                zf4Var.C0.add(Integer.valueOf(i));
                return;
            case 2:
                zf4Var.C0.remove(Integer.valueOf(i));
                return;
            default:
                zf4Var.C0.remove(Integer.valueOf(i));
                return;
        }
    }
}
