package defpackage;
public final class m52 implements Runnable {
    public final byte a;
    public final t52 b;
    public final rl5 c;

    public m52(t52 t52Var, rl5 rl5Var, byte b) {
        this.a = b;
        this.b = t52Var;
        this.c = rl5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rl5 rl5Var = this.c;
        t52 t52Var = this.b;
        switch (b) {
            case 0:
                try {
                    ((hn2) rl5Var).w();
                } catch (Exception unused) {
                }
                hm.c3(new m52(t52Var, rl5Var, (byte) 1));
                return;
            default:
                t52Var.T(rl5Var);
                return;
        }
    }
}
