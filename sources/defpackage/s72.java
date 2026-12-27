package defpackage;
public final class s72 implements Runnable {
    public final byte a;
    public final a82 b;
    public final zv5 c;

    public s72(a82 a82Var, zv5 zv5Var, byte b) {
        this.a = b;
        this.b = a82Var;
        this.c = zv5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zv5 zv5Var = this.c;
        a82 a82Var = this.b;
        switch (b) {
            case 0:
                try {
                    ((jq2) zv5Var).t();
                } catch (Exception unused) {
                }
                an.h3(new s72(a82Var, zv5Var, (byte) 1));
                return;
            default:
                a82Var.j0(zv5Var);
                return;
        }
    }
}
