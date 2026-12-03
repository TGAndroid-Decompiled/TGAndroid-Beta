package defpackage;
public final class m05 implements Runnable {
    public final byte a;
    public final g15 b;
    public final pic c;

    public m05(g15 g15Var, pic picVar, byte b) {
        this.a = b;
        this.b = g15Var;
        this.c = picVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pic picVar = this.c;
        g15 g15Var = this.b;
        switch (b) {
            case 0:
                if (picVar != null) {
                    picVar.a(Boolean.FALSE);
                }
                g15Var.dismiss();
                return;
            case 1:
                if (picVar != null) {
                    picVar.a(Boolean.FALSE);
                }
                g15Var.dismiss();
                return;
            default:
                if (picVar != null) {
                    picVar.a(Boolean.FALSE);
                }
                g15Var.dismiss();
                return;
        }
    }
}
