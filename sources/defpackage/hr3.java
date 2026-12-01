package defpackage;
public final class hr3 implements Runnable {
    public final byte a;
    public final nr3 b;

    public hr3(nr3 nr3Var, byte b) {
        this.a = b;
        this.b = nr3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nr3 nr3Var = this.b;
        switch (b) {
            case 0:
                nr3Var.b();
                return;
            case 1:
                nr3Var.e = false;
                kr3 kr3Var = nr3Var.s;
                if (kr3Var != null) {
                    kr3Var.a(true);
                    nr3Var.s = null;
                }
                mr3 mr3Var = nr3Var.n;
                if (mr3Var != null) {
                    mr3Var.a();
                }
                nr3Var.c = false;
                nr3Var.d();
                return;
            default:
                if (nr3Var.c && nr3Var.r != null) {
                    nr3Var.n.b(2131624012, 3500, ve6.N0("VideoConvertFail"));
                    nr3Var.c = false;
                    nr3Var.d();
                    return;
                }
                return;
        }
    }
}
