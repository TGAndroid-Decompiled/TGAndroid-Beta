package defpackage;
public final class c45 implements Runnable {
    public final byte a;
    public final x45 b;
    public final ubf c;

    public c45(x45 x45Var, ubf ubfVar, byte b) {
        this.a = b;
        this.b = x45Var;
        this.c = ubfVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ubf ubfVar = this.c;
        x45 x45Var = this.b;
        switch (b) {
            case 0:
                if (ubfVar != null) {
                    ubfVar.a(Boolean.FALSE);
                }
                x45Var.dismiss();
                return;
            case 1:
                if (ubfVar != null) {
                    ubfVar.a(Boolean.FALSE);
                }
                x45Var.dismiss();
                return;
            default:
                if (ubfVar != null) {
                    ubfVar.a(Boolean.FALSE);
                }
                x45Var.dismiss();
                return;
        }
    }
}
