package defpackage;
public final class mi4 implements Runnable {
    public final byte a;
    public final ui4 b;
    public final int c;

    public mi4(ui4 ui4Var, int i, byte b) {
        this.a = b;
        this.b = ui4Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ui4 ui4Var = this.b;
        switch (b) {
            case 0:
                ij4 ij4Var = ui4Var.g0;
                if (ij4Var != null) {
                    ij4Var.b(ui4Var, i);
                }
                ui4Var.g();
                return;
            case 1:
                ui4Var.F0.add(Integer.valueOf(i));
                return;
            case 2:
                ui4Var.F0.remove(Integer.valueOf(i));
                return;
            default:
                ui4Var.F0.remove(Integer.valueOf(i));
                return;
        }
    }
}
