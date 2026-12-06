package defpackage;
public final class gs3 implements Runnable {
    public final byte a;
    public final ms3 b;

    public gs3(ms3 ms3Var, byte b) {
        this.a = b;
        this.b = ms3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ms3 ms3Var = this.b;
        switch (b) {
            case 0:
                ms3Var.b();
                return;
            case 1:
                ms3Var.e = false;
                js3 js3Var = ms3Var.s;
                if (js3Var != null) {
                    js3Var.a(true);
                    ms3Var.s = null;
                }
                ls3 ls3Var = ms3Var.n;
                if (ls3Var != null) {
                    ls3Var.a();
                }
                ms3Var.c = false;
                ms3Var.d();
                return;
            default:
                if (ms3Var.c && ms3Var.r != null) {
                    ms3Var.n.b(2131624012, 3500, fg6.N0("VideoConvertFail"));
                    ms3Var.c = false;
                    ms3Var.d();
                    return;
                }
                return;
        }
    }
}
