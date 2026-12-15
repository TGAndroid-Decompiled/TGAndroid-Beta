package defpackage;
public final class nc7 implements Runnable {
    public final byte a;
    public final cd7 b;

    public nc7(cd7 cd7Var, byte b) {
        this.a = b;
        this.b = cd7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cd7 cd7Var = this.b;
        switch (b) {
            case 0:
                cd7Var.l();
                return;
            case 1:
                cd7Var.getClass();
                cza.f(false);
                cza czaVar = cd7Var.i0;
                if (czaVar != null) {
                    czaVar.b(cd7Var.F);
                }
                bm.f3(new nc7(cd7Var, (byte) 0));
                return;
            case 2:
                cza.f(false);
                cza czaVar2 = cd7Var.i0;
                if (czaVar2 != null) {
                    czaVar2.b(cd7Var.F);
                }
                bm.f3(new nc7(cd7Var, (byte) 3));
                return;
            default:
                cd7Var.k();
                return;
        }
    }
}
