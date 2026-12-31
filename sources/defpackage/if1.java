package defpackage;
public final class if1 implements omf {
    public final byte a;
    public final s25 b;

    public if1(s25 s25Var, byte b) {
        this.a = b;
        this.b = s25Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        s25 s25Var = this.b;
        switch (b) {
            case 0:
                s25Var.flush();
                return;
            default:
                s25Var.b();
                return;
        }
    }
}
