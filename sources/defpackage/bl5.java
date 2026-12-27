package defpackage;
public final class bl5 implements Runnable {
    public final byte a;
    public final cl5 b;

    public bl5(cl5 cl5Var, byte b) {
        this.a = b;
        this.b = cl5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cl5 cl5Var = this.b;
        switch (b) {
            case 0:
                wb wbVar = cl5Var.b;
                if (wbVar != null) {
                    wbVar.setVisibility(0);
                }
                an.i3(new bl5(cl5Var, (byte) 2), 16L);
                return;
            case 1:
                wb wbVar2 = cl5Var.b;
                if (wbVar2 != null) {
                    wbVar2.setVisibility(4);
                    return;
                }
                return;
            default:
                cl5Var.b();
                return;
        }
    }
}
