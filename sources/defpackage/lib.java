package defpackage;
public final class lib implements Runnable {
    public final byte a;
    public final rib b;

    public lib(rib ribVar, byte b) {
        this.a = b;
        this.b = ribVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rib ribVar = this.b;
        switch (b) {
            case 0:
                ribVar.b();
                return;
            case 1:
                bm.f3(new lib(ribVar, (byte) 0));
                return;
            case 2:
                ribVar.dismiss();
                return;
            default:
                kp9 kp9Var = ribVar.I;
                if (kp9Var != null) {
                    kp9Var.a(null);
                    ribVar.I = null;
                }
                ribVar.dismiss();
                return;
        }
    }
}
