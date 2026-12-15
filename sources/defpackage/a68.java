package defpackage;
public final class a68 implements Runnable {
    public final byte a;
    public final c68 b;
    public final oy c;

    public a68(c68 c68Var, oy oyVar, byte b) {
        this.a = b;
        this.b = c68Var;
        this.c = oyVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        oy oyVar = this.c;
        c68 c68Var = this.b;
        switch (b) {
            case 0:
                c68Var.p(oyVar, true);
                return;
            default:
                c68Var.f.f(new a68(c68Var, oyVar, (byte) 0));
                return;
        }
    }
}
