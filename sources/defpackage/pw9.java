package defpackage;
public final class pw9 implements Runnable {
    public final byte a;
    public final fx9 b;
    public final bx9 c;

    public pw9(fx9 fx9Var, bx9 bx9Var, Exception exc) {
        this.a = (byte) 2;
        this.b = fx9Var;
        this.c = bx9Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                fx9 fx9Var = this.b;
                bx9 bx9Var = this.c;
                ((vsb) fx9Var.e).c(bx9Var.a);
                return;
            case 1:
                fx9 fx9Var2 = this.b;
                bx9 bx9Var2 = this.c;
                ((vsb) fx9Var2.e).c(bx9Var2.a);
                return;
            default:
                fx9 fx9Var3 = this.b;
                bx9 bx9Var3 = this.c;
                cx9 cx9Var = fx9Var3.e;
                long j = bx9Var3.a;
                vsb vsbVar = (vsb) cx9Var;
                synchronized (vsbVar) {
                    vsbVar.c(j);
                }
                return;
        }
    }

    public pw9(fx9 fx9Var, bx9 bx9Var, int i, byte b) {
        this.a = b;
        this.b = fx9Var;
        this.c = bx9Var;
    }
}
