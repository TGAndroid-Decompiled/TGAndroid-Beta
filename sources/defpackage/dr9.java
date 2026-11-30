package defpackage;
public final class dr9 implements Runnable {
    public final byte a;
    public final tr9 b;
    public final pr9 c;

    public dr9(tr9 tr9Var, pr9 pr9Var, Exception exc) {
        this.a = (byte) 2;
        this.b = tr9Var;
        this.c = pr9Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                tr9 tr9Var = this.b;
                pr9 pr9Var = this.c;
                ((wmb) tr9Var.e).c(pr9Var.a);
                return;
            case 1:
                tr9 tr9Var2 = this.b;
                pr9 pr9Var2 = this.c;
                ((wmb) tr9Var2.e).c(pr9Var2.a);
                return;
            default:
                tr9 tr9Var3 = this.b;
                pr9 pr9Var3 = this.c;
                qr9 qr9Var = tr9Var3.e;
                long j = pr9Var3.a;
                wmb wmbVar = (wmb) qr9Var;
                synchronized (wmbVar) {
                    wmbVar.c(j);
                }
                return;
        }
    }

    public dr9(tr9 tr9Var, pr9 pr9Var, int i, byte b) {
        this.a = b;
        this.b = tr9Var;
        this.c = pr9Var;
    }
}
