package defpackage;
public final class gr3 implements Runnable {
    public final byte a;
    public final mr3 b;

    public gr3(mr3 mr3Var, byte b) {
        this.a = b;
        this.b = mr3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mr3 mr3Var = this.b;
        switch (b) {
            case 0:
                mr3Var.b();
                return;
            case 1:
                mr3Var.e = false;
                jr3 jr3Var = mr3Var.s;
                if (jr3Var != null) {
                    jr3Var.a(true);
                    mr3Var.s = null;
                }
                lr3 lr3Var = mr3Var.n;
                if (lr3Var != null) {
                    lr3Var.a();
                }
                mr3Var.c = false;
                mr3Var.d();
                return;
            default:
                if (mr3Var.c && mr3Var.r != null) {
                    mr3Var.n.b(2131624012, 3500, nd6.N0("VideoConvertFail"));
                    mr3Var.c = false;
                    mr3Var.d();
                    return;
                }
                return;
        }
    }
}
