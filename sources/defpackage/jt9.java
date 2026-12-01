package defpackage;
public final class jt9 implements Runnable {
    public final byte a;
    public final zt9 b;
    public final vt9 c;

    public jt9(zt9 zt9Var, vt9 vt9Var, Exception exc) {
        this.a = (byte) 2;
        this.b = zt9Var;
        this.c = vt9Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                zt9 zt9Var = this.b;
                vt9 vt9Var = this.c;
                ((hpb) zt9Var.e).c(vt9Var.a);
                return;
            case 1:
                zt9 zt9Var2 = this.b;
                vt9 vt9Var2 = this.c;
                ((hpb) zt9Var2.e).c(vt9Var2.a);
                return;
            default:
                zt9 zt9Var3 = this.b;
                vt9 vt9Var3 = this.c;
                wt9 wt9Var = zt9Var3.e;
                long j = vt9Var3.a;
                hpb hpbVar = (hpb) wt9Var;
                synchronized (hpbVar) {
                    hpbVar.c(j);
                }
                return;
        }
    }

    public jt9(zt9 zt9Var, vt9 vt9Var, int i, byte b) {
        this.a = b;
        this.b = zt9Var;
        this.c = vt9Var;
    }
}
