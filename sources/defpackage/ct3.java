package defpackage;
public final class ct3 implements Runnable {
    public final byte a;
    public final it3 b;

    public ct3(it3 it3Var, byte b) {
        this.a = b;
        this.b = it3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        it3 it3Var = this.b;
        switch (b) {
            case 0:
                it3Var.b();
                return;
            case 1:
                it3Var.e = false;
                ft3 ft3Var = it3Var.s;
                if (ft3Var != null) {
                    ft3Var.a(true);
                    it3Var.s = null;
                }
                ht3 ht3Var = it3Var.n;
                if (ht3Var != null) {
                    ht3Var.a();
                }
                it3Var.c = false;
                it3Var.d();
                return;
            default:
                if (it3Var.c && it3Var.r != null) {
                    it3Var.n.b(2131624012, 3500, wi6.N0("VideoConvertFail"));
                    it3Var.c = false;
                    it3Var.d();
                    return;
                }
                return;
        }
    }
}
