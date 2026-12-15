package defpackage;
public final class m53 implements Runnable {
    public final byte a;
    public final p53 b;
    public final Throwable c;

    public m53(p53 p53Var, Throwable th, byte b) {
        this.a = b;
        this.b = p53Var;
        this.c = th;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Throwable th = this.c;
        p53 p53Var = this.b;
        switch (b) {
            case 0:
                a53 a53Var = p53Var.f;
                if (a53Var != null) {
                    a53Var.M(new l43(new i1((byte) 26), th.getMessage()));
                    return;
                } else {
                    dy5.e("callback");
                    throw null;
                }
            default:
                a53 a53Var2 = p53Var.f;
                if (a53Var2 != null) {
                    a53Var2.M(new n33(th.getMessage(), (byte) 2));
                    return;
                } else {
                    dy5.e("callback");
                    throw null;
                }
        }
    }
}
