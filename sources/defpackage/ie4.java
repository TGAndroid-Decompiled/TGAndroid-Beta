package defpackage;
public final class ie4 implements Runnable {
    public final byte a;
    public final qe4 b;
    public final int c;

    public ie4(qe4 qe4Var, int i, byte b) {
        this.a = b;
        this.b = qe4Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        qe4 qe4Var = this.b;
        switch (b) {
            case 0:
                ef4 ef4Var = qe4Var.g0;
                if (ef4Var != null) {
                    ef4Var.b(qe4Var, i);
                }
                qe4Var.g();
                return;
            case 1:
                qe4Var.F0.add(Integer.valueOf(i));
                return;
            case 2:
                qe4Var.F0.remove(Integer.valueOf(i));
                return;
            default:
                qe4Var.F0.remove(Integer.valueOf(i));
                return;
        }
    }
}
