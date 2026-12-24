package defpackage;
public final class kkb implements Runnable {
    public final byte a;
    public final pkb b;

    public kkb(pkb pkbVar, byte b) {
        this.a = b;
        this.b = pkbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pkb pkbVar = this.b;
        switch (b) {
            case 0:
                pkbVar.b();
                return;
            case 1:
                bm.g3(new kkb(pkbVar, (byte) 0));
                return;
            case 2:
                pkbVar.dismiss();
                return;
            default:
                gr9 gr9Var = pkbVar.I;
                if (gr9Var != null) {
                    gr9Var.a(null);
                    pkbVar.I = null;
                }
                pkbVar.dismiss();
                return;
        }
    }
}
