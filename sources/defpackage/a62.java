package defpackage;
public final class a62 implements Runnable {
    public final byte a;
    public final i62 b;
    public final jp5 c;

    public a62(i62 i62Var, jp5 jp5Var, byte b) {
        this.a = b;
        this.b = i62Var;
        this.c = jp5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jp5 jp5Var = this.c;
        i62 i62Var = this.b;
        switch (b) {
            case 0:
                try {
                    ((ao2) jp5Var).y();
                } catch (Exception unused) {
                }
                am.f3(new a62(i62Var, jp5Var, (byte) 1));
                return;
            default:
                i62Var.i0(jp5Var);
                return;
        }
    }
}
