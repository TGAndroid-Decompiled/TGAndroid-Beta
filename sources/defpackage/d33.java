package defpackage;
public final class d33 implements Runnable {
    public final byte a;
    public final e33 b;
    public final f13 c;

    public d33(e33 e33Var, f13 f13Var, byte b) {
        this.a = b;
        this.b = e33Var;
        this.c = f13Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        f13 f13Var = this.c;
        e33 e33Var = this.b;
        switch (b) {
            case 0:
                q23 q23Var = e33Var.f;
                if (q23Var != null) {
                    q23Var.B(f13Var);
                    return;
                } else {
                    us5.e("callback");
                    throw null;
                }
            case 1:
                q23 q23Var2 = e33Var.f;
                if (q23Var2 != null) {
                    q23Var2.B(f13Var);
                    return;
                } else {
                    us5.e("callback");
                    throw null;
                }
            default:
                q23 q23Var3 = e33Var.f;
                if (q23Var3 != null) {
                    q23Var3.B(f13Var);
                    return;
                } else {
                    us5.e("callback");
                    throw null;
                }
        }
    }
}
