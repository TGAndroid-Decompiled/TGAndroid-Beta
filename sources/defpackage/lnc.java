package defpackage;
public final class lnc implements Runnable {
    public final byte a;
    public final dkb b;
    public final ob3 c;

    public lnc(dkb dkbVar, ob3 ob3Var, byte b) {
        this.a = b;
        this.b = dkbVar;
        this.c = ob3Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                dkb dkbVar = this.b;
                ob3 ob3Var = this.c;
                String str = wjc.a;
                dc3 dc3Var = ((o84) ((mnc) dkbVar.c)).a.s;
                ck U = dc3Var.U();
                dc3Var.V(U, 1015, new zb3(U, ob3Var, (byte) 24));
                return;
            default:
                dkb dkbVar2 = this.b;
                ob3 ob3Var2 = this.c;
                synchronized (ob3Var2) {
                }
                String str2 = wjc.a;
                t84 t84Var = ((o84) ((mnc) dkbVar2.c)).a;
                dc3 dc3Var2 = t84Var.s;
                ck R = dc3Var2.R((d47) dc3Var2.d.e);
                dc3Var2.V(R, 1020, new dv2(R, ob3Var2, (byte) 17));
                t84Var.S = null;
                return;
        }
    }
}
