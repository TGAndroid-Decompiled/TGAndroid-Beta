package defpackage;
public final class eq8 implements Runnable {
    public final byte a;
    public final jq8 b;

    public eq8(jq8 jq8Var, byte b) {
        this.a = b;
        this.b = jq8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jq8 jq8Var = this.b;
        switch (b) {
            case 0:
                nk2 nk2Var = jq8Var.h;
                if (nk2Var != null) {
                    nk2Var.close();
                    return;
                }
                return;
            default:
                jq8Var.a();
                return;
        }
    }
}
