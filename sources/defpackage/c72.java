package defpackage;
public final class c72 implements Runnable {
    public final byte a;
    public final k72 b;
    public final bv5 c;

    public c72(k72 k72Var, bv5 bv5Var, byte b) {
        this.a = b;
        this.b = k72Var;
        this.c = bv5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bv5 bv5Var = this.c;
        k72 k72Var = this.b;
        switch (b) {
            case 0:
                try {
                    ((pp2) bv5Var).x();
                } catch (Exception unused) {
                }
                cm.f3(new c72(k72Var, bv5Var, (byte) 1));
                return;
            default:
                k72Var.i0(bv5Var);
                return;
        }
    }
}
