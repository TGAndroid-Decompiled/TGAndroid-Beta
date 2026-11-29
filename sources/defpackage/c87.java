package defpackage;
public final class c87 implements Runnable {
    public final byte a;
    public final r87 b;

    public c87(r87 r87Var, byte b) {
        this.a = b;
        this.b = r87Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        r87 r87Var = this.b;
        switch (b) {
            case 0:
                r87Var.l();
                return;
            case 1:
                r87Var.getClass();
                hsa.f(false);
                hsa hsaVar = r87Var.i0;
                if (hsaVar != null) {
                    hsaVar.b(r87Var.F);
                }
                hm.c3(new c87(r87Var, (byte) 0));
                return;
            case 2:
                hsa.f(false);
                hsa hsaVar2 = r87Var.i0;
                if (hsaVar2 != null) {
                    hsaVar2.b(r87Var.F);
                }
                hm.c3(new c87(r87Var, (byte) 3));
                return;
            default:
                r87Var.k();
                return;
        }
    }
}
