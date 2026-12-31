package defpackage;
public final class j50 implements Runnable {
    public final byte a;
    public final e17 b;
    public final ojh c;

    public j50(e17 e17Var, ojh ojhVar, byte b) {
        this.a = b;
        this.b = e17Var;
        this.c = ojhVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ojh ojhVar = this.c;
        e17 e17Var = this.b;
        switch (b) {
            case 0:
                String str = pjf.a;
                ua3 ua3Var = ((y74) ((l50) e17Var.c)).a.s;
                cl U = ua3Var.U();
                ua3Var.V(U, 1032, new ta3(U, ojhVar, (byte) 11));
                return;
            default:
                String str2 = pjf.a;
                ua3 ua3Var2 = ((y74) ((l50) e17Var.c)).a.s;
                cl U2 = ua3Var2.U();
                ua3Var2.V(U2, 1031, new qa3(U2, ojhVar, (byte) 24));
                return;
        }
    }
}
