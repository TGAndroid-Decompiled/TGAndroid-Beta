package defpackage;
public final class ld7 implements Runnable {
    public final byte a;
    public final be7 b;

    public ld7(be7 be7Var, byte b) {
        this.a = b;
        this.b = be7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        be7 be7Var = this.b;
        switch (b) {
            case 0:
                be7Var.l();
                return;
            case 1:
                be7Var.getClass();
                jza.f(false);
                jza jzaVar = be7Var.l0;
                if (jzaVar != null) {
                    jzaVar.b(be7Var.I);
                }
                nm.h3(new ld7(be7Var, (byte) 0));
                return;
            case 2:
                jza.f(false);
                jza jzaVar2 = be7Var.l0;
                if (jzaVar2 != null) {
                    jzaVar2.b(be7Var.I);
                }
                nm.h3(new ld7(be7Var, (byte) 3));
                return;
            default:
                be7Var.k();
                return;
        }
    }
}
