package defpackage;
public final class h35 implements Runnable {
    public final byte a;
    public final r04 b;
    public final int c;

    public h35(r04 r04Var, int i, byte b) {
        this.a = b;
        this.b = r04Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        r04 r04Var = this.b;
        switch (b) {
            case 0:
                f07 f07Var = ((j35) ((no3) r04Var.f).d).d;
                if (f07Var != null) {
                    f07Var.j(i);
                    return;
                }
                return;
            default:
                f07 f07Var2 = ((j35) ((no3) r04Var.f).d).d;
                if (f07Var2 != null) {
                    f07Var2.k(i);
                    return;
                }
                return;
        }
    }
}
