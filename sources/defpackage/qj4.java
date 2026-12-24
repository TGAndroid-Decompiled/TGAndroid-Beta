package defpackage;
public final class qj4 implements Runnable {
    public final byte a;
    public final yj4 b;
    public final int c;

    public qj4(yj4 yj4Var, int i, byte b) {
        this.a = b;
        this.b = yj4Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        yj4 yj4Var = this.b;
        switch (b) {
            case 0:
                mk4 mk4Var = yj4Var.h0;
                if (mk4Var != null) {
                    mk4Var.b(yj4Var, i);
                }
                yj4Var.g();
                return;
            case 1:
                yj4Var.G0.add(Integer.valueOf(i));
                return;
            case 2:
                yj4Var.G0.remove(Integer.valueOf(i));
                return;
            default:
                yj4Var.G0.remove(Integer.valueOf(i));
                return;
        }
    }
}
