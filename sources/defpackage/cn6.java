package defpackage;
public final class cn6 implements Runnable {
    public final byte a;
    public final mn6 b;

    public cn6(mn6 mn6Var, byte b) {
        this.a = b;
        this.b = mn6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mn6 mn6Var = this.b;
        switch (b) {
            case 0:
                kn6 kn6Var = mn6Var.a;
                nn6 nn6Var = mn6Var.h0;
                kn6 kn6Var2 = mn6Var.b;
                if (kn6Var2 != null) {
                    if (nn6Var.d0) {
                        kn6Var.clearFocus();
                        kn6Var2.clearFocus();
                    } else if (kn6Var.length() != 0) {
                        kn6Var2.requestFocus();
                        if (!mn6Var.U) {
                            kn6Var2.setSelection(kn6Var2.length());
                        }
                        nn6Var.N1(kn6Var2);
                    } else {
                        kn6Var.requestFocus();
                        nn6Var.N1(kn6Var);
                    }
                }
                if (nn6Var.G == 0) {
                    mn6Var.s();
                    return;
                }
                return;
            case 1:
                mn6Var.postDelayed(new cn6(mn6Var, (byte) 2), 200L);
                return;
            case 2:
                mn6Var.h(null);
                return;
            case 3:
                mn6Var.t(true);
                return;
            default:
                mn6Var.h0.N1(mn6Var.b);
                return;
        }
    }
}
