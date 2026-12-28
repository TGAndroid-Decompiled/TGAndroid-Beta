package defpackage;
public final class b45 implements Runnable {
    public final byte a;
    public final w45 b;
    public final d8f c;

    public b45(w45 w45Var, d8f d8fVar, byte b) {
        this.a = b;
        this.b = w45Var;
        this.c = d8fVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        d8f d8fVar = this.c;
        w45 w45Var = this.b;
        switch (b) {
            case 0:
                if (d8fVar != null) {
                    d8fVar.a(Boolean.FALSE);
                }
                w45Var.dismiss();
                return;
            case 1:
                if (d8fVar != null) {
                    d8fVar.a(Boolean.FALSE);
                }
                w45Var.dismiss();
                return;
            default:
                if (d8fVar != null) {
                    d8fVar.a(Boolean.FALSE);
                }
                w45Var.dismiss();
                return;
        }
    }
}
