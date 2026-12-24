package defpackage;
public final class gl9 implements Runnable {
    public final byte a;
    public final ml9 b;

    public gl9(ml9 ml9Var, byte b) {
        this.a = b;
        this.b = ml9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ml9 ml9Var = this.b;
        switch (b) {
            case 0:
                ll9 ll9Var = ml9Var.a;
                if (ll9Var != null) {
                    ll9Var.z();
                    return;
                }
                return;
            case 1:
                ml9Var.c.a(ml9Var.r);
                kl9 kl9Var = ml9Var.d;
                kl9Var.getClass();
                kl9Var.postRunnable(new jl9(kl9Var, (byte) 1));
                ml9Var.d = null;
                return;
            default:
                ml9Var.c.q(ml9Var.y);
                return;
        }
    }
}
