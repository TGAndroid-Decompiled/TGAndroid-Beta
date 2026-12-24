package defpackage;
public final class rt5 implements Runnable {
    public final byte a;
    public final st5 b;

    public rt5(st5 st5Var, byte b) {
        this.a = b;
        this.b = st5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        st5 st5Var = this.b;
        switch (b) {
            case 0:
                st5Var.e.Q(true);
                return;
            default:
                st5Var.e.Q(true);
                return;
        }
    }
}
