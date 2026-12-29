package defpackage;
public final class gu7 implements Runnable {
    public final byte a;
    public final xu7 b;
    public final yu7 c;

    public gu7(xu7 xu7Var, yu7 yu7Var, byte b) {
        this.a = b;
        this.b = xu7Var;
        this.c = yu7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yu7 yu7Var = this.c;
        xu7 xu7Var = this.b;
        switch (b) {
            case 0:
                xu7Var.F0(yu7Var.g);
                return;
            case 1:
                xu7Var.F0(yu7Var.h);
                return;
            case 2:
                xu7Var.F0(yu7Var.d);
                return;
            default:
                xu7Var.getClass();
                if (!yu7Var.j) {
                    yu7Var.j = true;
                    for (int i = 0; i < 2; i++) {
                        su7 su7Var = xu7Var.b[i].h;
                        if (su7Var != null) {
                            su7Var.j3.O(true);
                        }
                    }
                    return;
                }
                return;
        }
    }
}
