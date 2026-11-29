package defpackage;
public final class cc4 implements Runnable {
    public final byte a;
    public final kc4 b;
    public final int c;

    public cc4(kc4 kc4Var, int i, byte b) {
        this.a = b;
        this.b = kc4Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        kc4 kc4Var = this.b;
        switch (b) {
            case 0:
                yc4 yc4Var = kc4Var.g0;
                if (yc4Var != null) {
                    yc4Var.b(kc4Var, i);
                }
                kc4Var.g();
                return;
            case 1:
                kc4Var.F0.add(Integer.valueOf(i));
                return;
            case 2:
                kc4Var.F0.remove(Integer.valueOf(i));
                return;
            default:
                kc4Var.F0.remove(Integer.valueOf(i));
                return;
        }
    }
}
