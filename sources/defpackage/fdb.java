package defpackage;
public final class fdb implements Runnable {
    public final byte a;
    public final ldb b;

    public fdb(ldb ldbVar, byte b) {
        this.a = b;
        this.b = ldbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ldb ldbVar = this.b;
        switch (b) {
            case 0:
                ldbVar.b();
                return;
            case 1:
                gl.d3(new fdb(ldbVar, (byte) 0));
                return;
            case 2:
                ldbVar.dismiss();
                return;
            default:
                km9 km9Var = ldbVar.I;
                if (km9Var != null) {
                    km9Var.a(null);
                    ldbVar.I = null;
                }
                ldbVar.dismiss();
                return;
        }
    }
}
