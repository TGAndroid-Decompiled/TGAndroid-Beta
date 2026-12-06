package defpackage;
public final class va7 implements Runnable {
    public final byte a;
    public final kb7 b;

    public va7(kb7 kb7Var, byte b) {
        this.a = b;
        this.b = kb7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kb7 kb7Var = this.b;
        switch (b) {
            case 0:
                kb7Var.l();
                return;
            case 1:
                kb7Var.getClass();
                zwa.f(false);
                zwa zwaVar = kb7Var.i0;
                if (zwaVar != null) {
                    zwaVar.b(kb7Var.F);
                }
                ul.e3(new va7(kb7Var, (byte) 0));
                return;
            case 2:
                zwa.f(false);
                zwa zwaVar2 = kb7Var.i0;
                if (zwaVar2 != null) {
                    zwaVar2.b(kb7Var.F);
                }
                ul.e3(new va7(kb7Var, (byte) 3));
                return;
            default:
                kb7Var.k();
                return;
        }
    }
}
