package defpackage;
public final class ju6 implements Runnable {
    public final byte a;
    public final jq3 b;

    public ju6(jq3 jq3Var, byte b) {
        this.a = b;
        this.b = jq3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jq3 jq3Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new ju6(jq3Var, (byte) 1));
                return;
            default:
                jq3Var.a("CANCELLED");
                return;
        }
    }
}
