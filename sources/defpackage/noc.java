package defpackage;
public final class noc implements Runnable {
    public final byte a;
    public final vec b;
    public final yb3 c;

    public noc(vec vecVar, yb3 yb3Var, byte b) {
        this.a = b;
        this.b = vecVar;
        this.c = yb3Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                vec vecVar = this.b;
                yb3 yb3Var = this.c;
                String str = wkc.a;
                nc3 nc3Var = ((w84) ((ooc) vecVar.c)).a.s;
                ok U = nc3Var.U();
                nc3Var.V(U, 1015, new jc3(U, yb3Var, (byte) 24));
                return;
            default:
                vec vecVar2 = this.b;
                yb3 yb3Var2 = this.c;
                synchronized (yb3Var2) {
                }
                String str2 = wkc.a;
                b94 b94Var = ((w84) ((ooc) vecVar2.c)).a;
                nc3 nc3Var2 = b94Var.s;
                ok R = nc3Var2.R((n57) nc3Var2.d.e);
                nc3Var2.V(R, 1020, new nv2(R, yb3Var2, (byte) 17));
                b94Var.S = null;
                return;
        }
    }
}
