package defpackage;
public final class nz7 implements Runnable {
    public final byte a;
    public final o08 b;
    public final int c;

    public nz7(o08 o08Var, int i, byte b) {
        this.a = b;
        this.b = o08Var;
        this.c = i;
    }

    @Override
    public final void run() {
        j08 j08Var;
        byte b = this.a;
        int i = this.c;
        o08 o08Var = this.b;
        switch (b) {
            case 0:
                o08Var.e2(i);
                return;
            case 1:
                if (!o08Var.h && (j08Var = o08Var.b[i].h) != null) {
                    j08Var.post(new nz7(o08Var, i, (byte) 2));
                    return;
                }
                return;
            case 2:
                o08Var.H1(i);
                return;
            case 3:
                o08Var.J1(i);
                o08Var.H1(i);
                o08Var.e2(i);
                return;
            default:
                o08Var.J1(i);
                o08Var.H1(i);
                o08Var.m2();
                o08Var.j2(i, false);
                return;
        }
    }
}
