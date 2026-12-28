package defpackage;
public final class f68 implements Runnable {
    public final byte a;
    public final i68 b;

    public f68(i68 i68Var, byte b) {
        this.a = b;
        this.b = i68Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        i68 i68Var = this.b;
        switch (b) {
            case 0:
                i68Var.c = null;
                p77 p77Var = i68Var.a;
                if (p77Var != null) {
                    p77Var.e0();
                    return;
                }
                return;
            default:
                i68Var.b();
                return;
        }
    }
}
