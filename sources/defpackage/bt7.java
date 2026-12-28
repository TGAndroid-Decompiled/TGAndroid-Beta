package defpackage;
public final class bt7 implements Runnable {
    public final byte a;
    public final st7 b;
    public final tt7 c;

    public bt7(st7 st7Var, tt7 tt7Var, byte b) {
        this.a = b;
        this.b = st7Var;
        this.c = tt7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tt7 tt7Var = this.c;
        st7 st7Var = this.b;
        switch (b) {
            case 0:
                st7Var.F0(tt7Var.g);
                return;
            case 1:
                st7Var.F0(tt7Var.h);
                return;
            case 2:
                st7Var.F0(tt7Var.d);
                return;
            default:
                st7Var.getClass();
                if (!tt7Var.j) {
                    tt7Var.j = true;
                    for (int i = 0; i < 2; i++) {
                        nt7 nt7Var = st7Var.b[i].h;
                        if (nt7Var != null) {
                            nt7Var.j3.O(true);
                        }
                    }
                    return;
                }
                return;
        }
    }
}
