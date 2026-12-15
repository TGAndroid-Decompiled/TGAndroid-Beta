package defpackage;
public final class l1b implements Runnable {
    public final byte a;
    public final p4b b;
    public final y15 c;

    public l1b(p4b p4bVar, y15 y15Var, byte b) {
        this.a = b;
        this.b = p4bVar;
        this.c = y15Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        y15 y15Var = this.c;
        p4b p4bVar = this.b;
        switch (b) {
            case 0:
                if (y15Var != null) {
                    y15Var.dismiss();
                    p4bVar.M0 = true;
                }
                p4bVar.dismiss();
                return;
            default:
                if (y15Var != null) {
                    y15Var.dismiss();
                    p4bVar.M0 = true;
                }
                p4bVar.dismiss();
                return;
        }
    }
}
