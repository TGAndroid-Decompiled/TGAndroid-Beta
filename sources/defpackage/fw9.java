package defpackage;
public final class fw9 implements Runnable {
    public final byte a;
    public final ww9 b;
    public final sw9 c;

    public fw9(ww9 ww9Var, sw9 sw9Var, Exception exc) {
        this.a = (byte) 2;
        this.b = ww9Var;
        this.c = sw9Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                ww9 ww9Var = this.b;
                sw9 sw9Var = this.c;
                ((qsb) ww9Var.e).c(sw9Var.a);
                return;
            case 1:
                ww9 ww9Var2 = this.b;
                sw9 sw9Var2 = this.c;
                ((qsb) ww9Var2.e).c(sw9Var2.a);
                return;
            default:
                ww9 ww9Var3 = this.b;
                sw9 sw9Var3 = this.c;
                tw9 tw9Var = ww9Var3.e;
                long j = sw9Var3.a;
                qsb qsbVar = (qsb) tw9Var;
                synchronized (qsbVar) {
                    qsbVar.c(j);
                }
                return;
        }
    }

    public fw9(ww9 ww9Var, sw9 sw9Var, int i, byte b) {
        this.a = b;
        this.b = ww9Var;
        this.c = sw9Var;
    }
}
