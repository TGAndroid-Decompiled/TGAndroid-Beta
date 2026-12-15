package defpackage;
public final class px9 implements Runnable {
    public final byte a;
    public final fy9 b;
    public final by9 c;

    public px9(fy9 fy9Var, by9 by9Var, Exception exc) {
        this.a = (byte) 2;
        this.b = fy9Var;
        this.c = by9Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                fy9 fy9Var = this.b;
                by9 by9Var = this.c;
                ((lub) fy9Var.e).c(by9Var.a);
                return;
            case 1:
                fy9 fy9Var2 = this.b;
                by9 by9Var2 = this.c;
                ((lub) fy9Var2.e).c(by9Var2.a);
                return;
            default:
                fy9 fy9Var3 = this.b;
                by9 by9Var3 = this.c;
                cy9 cy9Var = fy9Var3.e;
                long j = by9Var3.a;
                lub lubVar = (lub) cy9Var;
                synchronized (lubVar) {
                    lubVar.c(j);
                }
                return;
        }
    }

    public px9(fy9 fy9Var, by9 by9Var, int i, byte b) {
        this.a = b;
        this.b = fy9Var;
        this.c = by9Var;
    }
}
