package defpackage;
public final class lr9 implements Runnable {
    public final byte a;
    public final bs9 b;
    public final xr9 c;

    public lr9(bs9 bs9Var, xr9 xr9Var, Exception exc) {
        this.a = (byte) 2;
        this.b = bs9Var;
        this.c = xr9Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                bs9 bs9Var = this.b;
                xr9 xr9Var = this.c;
                ((inb) bs9Var.e).c(xr9Var.a);
                return;
            case 1:
                bs9 bs9Var2 = this.b;
                xr9 xr9Var2 = this.c;
                ((inb) bs9Var2.e).c(xr9Var2.a);
                return;
            default:
                bs9 bs9Var3 = this.b;
                xr9 xr9Var3 = this.c;
                yr9 yr9Var = bs9Var3.e;
                long j = xr9Var3.a;
                inb inbVar = (inb) yr9Var;
                synchronized (inbVar) {
                    inbVar.c(j);
                }
                return;
        }
    }

    public lr9(bs9 bs9Var, xr9 xr9Var, int i, byte b) {
        this.a = b;
        this.b = bs9Var;
        this.c = xr9Var;
    }
}
