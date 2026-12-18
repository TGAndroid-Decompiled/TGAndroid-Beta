package defpackage;
public final class py7 implements Runnable {
    public final byte a;
    public final pz7 b;
    public final int c;

    public py7(pz7 pz7Var, int i, byte b) {
        this.a = b;
        this.b = pz7Var;
        this.c = i;
    }

    @Override
    public final void run() {
        kz7 kz7Var;
        byte b = this.a;
        int i = this.c;
        pz7 pz7Var = this.b;
        switch (b) {
            case 0:
                pz7Var.e2(i);
                return;
            case 1:
                if (!pz7Var.h && (kz7Var = pz7Var.b[i].g) != null) {
                    kz7Var.post(new py7(pz7Var, i, (byte) 2));
                    return;
                }
                return;
            case 2:
                pz7Var.J1(i);
                return;
            case 3:
                pz7Var.L1(i);
                pz7Var.J1(i);
                pz7Var.e2(i);
                return;
            default:
                pz7Var.L1(i);
                pz7Var.J1(i);
                pz7Var.m2();
                pz7Var.j2(i, false);
                return;
        }
    }
}
