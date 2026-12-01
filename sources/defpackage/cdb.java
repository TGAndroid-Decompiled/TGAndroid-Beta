package defpackage;
public final class cdb implements Runnable {
    public final byte a;
    public final idb b;

    public cdb(idb idbVar, byte b) {
        this.a = b;
        this.b = idbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        idb idbVar = this.b;
        switch (b) {
            case 0:
                idbVar.b();
                return;
            case 1:
                gl.d3(new cdb(idbVar, (byte) 0));
                return;
            case 2:
                idbVar.dismiss();
                return;
            default:
                hm9 hm9Var = idbVar.I;
                if (hm9Var != null) {
                    hm9Var.a(null);
                    idbVar.I = null;
                }
                idbVar.dismiss();
                return;
        }
    }
}
