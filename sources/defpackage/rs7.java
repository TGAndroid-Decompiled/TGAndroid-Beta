package defpackage;
public final class rs7 implements Runnable {
    public final byte a;
    public final st7 b;
    public final int c;

    public rs7(st7 st7Var, int i, byte b) {
        this.a = b;
        this.b = st7Var;
        this.c = i;
    }

    @Override
    public final void run() {
        nt7 nt7Var;
        byte b = this.a;
        int i = this.c;
        st7 st7Var = this.b;
        switch (b) {
            case 0:
                st7Var.e2(i);
                return;
            case 1:
                if (!st7Var.h && (nt7Var = st7Var.b[i].h) != null) {
                    nt7Var.post(new rs7(st7Var, i, (byte) 2));
                    return;
                }
                return;
            case 2:
                st7Var.H1(i);
                return;
            case 3:
                st7Var.J1(i);
                st7Var.H1(i);
                st7Var.e2(i);
                return;
            default:
                st7Var.J1(i);
                st7Var.H1(i);
                st7Var.m2();
                st7Var.j2(i, false);
                return;
        }
    }
}
