package defpackage;
public final class jh1 implements nzc {
    public final byte a;
    public final r95 b;

    public jh1(r95 r95Var, byte b) {
        this.a = b;
        this.b = r95Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        r95 r95Var = this.b;
        switch (b) {
            case 0:
                r95Var.flush();
                return;
            default:
                r95Var.b();
                return;
        }
    }
}
