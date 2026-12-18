package defpackage;
public final class iq9 implements Runnable {
    public final byte a;
    public final jq9 b;

    public iq9(jq9 jq9Var, byte b) {
        this.a = b;
        this.b = jq9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jq9 jq9Var = this.b;
        switch (b) {
            case 0:
                lq9 lq9Var = jq9Var.b.d;
                if (lq9Var != null) {
                    lq9Var.postRunnable(lq9Var.x);
                    return;
                }
                return;
            case 1:
                lq9 lq9Var2 = jq9Var.b.d;
                if (lq9Var2 != null) {
                    lq9Var2.postRunnable(lq9Var2.x);
                    return;
                }
                return;
            default:
                nq9 nq9Var = jq9Var.b;
                lq9 lq9Var3 = nq9Var.d;
                lq9Var3.getClass();
                lq9Var3.postRunnable(new kq9(lq9Var3, (byte) 1));
                nq9Var.d = null;
                return;
        }
    }
}
