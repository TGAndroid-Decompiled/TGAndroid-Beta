package defpackage;
public final class jib implements Runnable {
    public final byte a;
    public final pib b;

    public jib(pib pibVar, byte b) {
        this.a = b;
        this.b = pibVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pib pibVar = this.b;
        switch (b) {
            case 0:
                pibVar.b();
                return;
            case 1:
                bm.f3(new jib(pibVar, (byte) 0));
                return;
            case 2:
                pibVar.dismiss();
                return;
            default:
                ip9 ip9Var = pibVar.I;
                if (ip9Var != null) {
                    ip9Var.a(null);
                    pibVar.I = null;
                }
                pibVar.dismiss();
                return;
        }
    }
}
