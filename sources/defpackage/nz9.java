package defpackage;
public final class nz9 implements Runnable {
    public final byte a;
    public final c0a b;
    public final yz9 c;

    public nz9(c0a c0aVar, yz9 yz9Var, Exception exc) {
        this.a = (byte) 2;
        this.b = c0aVar;
        this.c = yz9Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                c0a c0aVar = this.b;
                yz9 yz9Var = this.c;
                ((vwb) c0aVar.e).c(yz9Var.a);
                return;
            case 1:
                c0a c0aVar2 = this.b;
                yz9 yz9Var2 = this.c;
                ((vwb) c0aVar2.e).c(yz9Var2.a);
                return;
            default:
                c0a c0aVar3 = this.b;
                yz9 yz9Var3 = this.c;
                zz9 zz9Var = c0aVar3.e;
                long j = yz9Var3.a;
                vwb vwbVar = (vwb) zz9Var;
                synchronized (vwbVar) {
                    vwbVar.c(j);
                }
                return;
        }
    }

    public nz9(c0a c0aVar, yz9 yz9Var, int i, byte b) {
        this.a = b;
        this.b = c0aVar;
        this.c = yz9Var;
    }
}
