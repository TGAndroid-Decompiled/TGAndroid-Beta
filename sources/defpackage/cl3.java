package defpackage;
public final class cl3 implements Runnable {
    public final byte a;
    public final jl3 b;

    public cl3(jl3 jl3Var, byte b) {
        this.a = b;
        this.b = jl3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jl3 jl3Var = this.b;
        switch (b) {
            case 0:
                for (xk3 xk3Var : jl3Var.S.f0) {
                    ((b86) xk3Var.a.getLayoutManager()).u = false;
                }
                return;
            default:
                jl3Var.K();
                return;
        }
    }
}
