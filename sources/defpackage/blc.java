package defpackage;
public final class blc implements Runnable {
    public final byte a;
    public final xhb b;
    public final va3 c;

    public blc(xhb xhbVar, va3 va3Var, byte b) {
        this.a = b;
        this.b = xhbVar;
        this.c = va3Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                xhb xhbVar = this.b;
                va3 va3Var = this.c;
                String str = mhc.a;
                kb3 kb3Var = ((t74) ((clc) xhbVar.c)).a.s;
                tj U = kb3Var.U();
                kb3Var.V(U, 1015, new gb3(U, va3Var, (byte) 24));
                return;
            default:
                xhb xhbVar2 = this.b;
                va3 va3Var2 = this.c;
                synchronized (va3Var2) {
                }
                String str2 = mhc.a;
                y74 y74Var = ((t74) ((clc) xhbVar2.c)).a;
                kb3 kb3Var2 = y74Var.s;
                tj R = kb3Var2.R((y27) kb3Var2.d.e);
                kb3Var2.V(R, 1020, new ku2(R, va3Var2, (byte) 17));
                y74Var.S = null;
                return;
        }
    }
}
