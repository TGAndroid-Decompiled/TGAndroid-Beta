package defpackage;
public final class gj7 implements Runnable {
    public final byte a;
    public final vj7 b;

    public gj7(vj7 vj7Var, byte b) {
        this.a = b;
        this.b = vj7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vj7 vj7Var = this.b;
        switch (b) {
            case 0:
                vj7Var.l();
                return;
            case 1:
                vj7Var.getClass();
                q8b.f(false);
                q8b q8bVar = vj7Var.l0;
                if (q8bVar != null) {
                    q8bVar.b(vj7Var.I);
                }
                an.h3(new gj7(vj7Var, (byte) 0));
                return;
            case 2:
                q8b.f(false);
                q8b q8bVar2 = vj7Var.l0;
                if (q8bVar2 != null) {
                    q8bVar2.b(vj7Var.I);
                }
                an.h3(new gj7(vj7Var, (byte) 3));
                return;
            default:
                vj7Var.k();
                return;
        }
    }
}
