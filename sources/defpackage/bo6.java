package defpackage;
public final class bo6 implements Runnable {
    public final byte a;
    public final ko6 b;

    public bo6(ko6 ko6Var, byte b) {
        this.a = b;
        this.b = ko6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ko6 ko6Var = this.b;
        switch (b) {
            case 0:
                io6 io6Var = ko6Var.a;
                lo6 lo6Var = ko6Var.h0;
                io6 io6Var2 = ko6Var.b;
                if (io6Var2 != null) {
                    if (lo6Var.d0) {
                        io6Var.clearFocus();
                        io6Var2.clearFocus();
                    } else if (io6Var.length() != 0) {
                        io6Var2.requestFocus();
                        if (!ko6Var.U) {
                            io6Var2.setSelection(io6Var2.length());
                        }
                        lo6Var.O1(io6Var2);
                    } else {
                        io6Var.requestFocus();
                        lo6Var.O1(io6Var);
                    }
                }
                if (lo6Var.G == 0) {
                    ko6Var.s();
                    return;
                }
                return;
            case 1:
                ko6Var.postDelayed(new bo6(ko6Var, (byte) 2), 200L);
                return;
            case 2:
                ko6Var.h(null);
                return;
            case 3:
                ko6Var.t(true);
                return;
            default:
                ko6Var.h0.O1(ko6Var.b);
                return;
        }
    }
}
