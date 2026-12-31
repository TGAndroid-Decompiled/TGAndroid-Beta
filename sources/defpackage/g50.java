package defpackage;
public final class g50 implements Runnable {
    public final byte a;
    public final e17 b;
    public final Exception c;

    public g50(e17 e17Var, Exception exc, byte b) {
        this.a = b;
        this.b = e17Var;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        e17 e17Var = this.b;
        switch (b) {
            case 0:
                String str = pjf.a;
                ua3 ua3Var = ((y74) ((l50) e17Var.c)).a.s;
                cl U = ua3Var.U();
                ua3Var.V(U, 1029, new qa3(U, exc, (byte) 9));
                return;
            default:
                String str2 = pjf.a;
                ua3 ua3Var2 = ((y74) ((l50) e17Var.c)).a.s;
                cl U2 = ua3Var2.U();
                ua3Var2.V(U2, 1014, new ta3(U2, exc, (byte) 1));
                return;
        }
    }
}
