package defpackage;
public final class do6 implements Runnable {
    public final byte a;
    public final mo6 b;

    public do6(mo6 mo6Var, byte b) {
        this.a = b;
        this.b = mo6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mo6 mo6Var = this.b;
        switch (b) {
            case 0:
                ko6 ko6Var = mo6Var.a;
                no6 no6Var = mo6Var.h0;
                ko6 ko6Var2 = mo6Var.b;
                if (ko6Var2 != null) {
                    if (no6Var.d0) {
                        ko6Var.clearFocus();
                        ko6Var2.clearFocus();
                    } else if (ko6Var.length() != 0) {
                        ko6Var2.requestFocus();
                        if (!mo6Var.U) {
                            ko6Var2.setSelection(ko6Var2.length());
                        }
                        no6Var.O1(ko6Var2);
                    } else {
                        ko6Var.requestFocus();
                        no6Var.O1(ko6Var);
                    }
                }
                if (no6Var.G == 0) {
                    mo6Var.s();
                    return;
                }
                return;
            case 1:
                mo6Var.postDelayed(new do6(mo6Var, (byte) 2), 200L);
                return;
            case 2:
                mo6Var.h(null);
                return;
            case 3:
                mo6Var.t(true);
                return;
            default:
                mo6Var.h0.O1(mo6Var.b);
                return;
        }
    }
}
