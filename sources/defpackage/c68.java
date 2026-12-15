package defpackage;
public final class c68 implements Runnable {
    public final byte a;
    public final e68 b;
    public final oy c;

    public c68(e68 e68Var, oy oyVar, byte b) {
        this.a = b;
        this.b = e68Var;
        this.c = oyVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        oy oyVar = this.c;
        e68 e68Var = this.b;
        switch (b) {
            case 0:
                e68Var.p(oyVar, true);
                return;
            default:
                e68Var.f.f(new c68(e68Var, oyVar, (byte) 0));
                return;
        }
    }
}
