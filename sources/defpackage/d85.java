package defpackage;
public final class d85 implements Runnable {
    public final byte a;
    public final x85 b;
    public final qhe c;

    public d85(x85 x85Var, qhe qheVar, byte b) {
        this.a = b;
        this.b = x85Var;
        this.c = qheVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qhe qheVar = this.c;
        x85 x85Var = this.b;
        switch (b) {
            case 0:
                if (qheVar != null) {
                    qheVar.a(Boolean.FALSE);
                }
                x85Var.dismiss();
                return;
            case 1:
                if (qheVar != null) {
                    qheVar.a(Boolean.FALSE);
                }
                x85Var.dismiss();
                return;
            default:
                if (qheVar != null) {
                    qheVar.a(Boolean.FALSE);
                }
                x85Var.dismiss();
                return;
        }
    }
}
