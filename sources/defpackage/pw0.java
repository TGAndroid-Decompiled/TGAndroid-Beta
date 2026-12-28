package defpackage;
public final class pw0 implements Runnable {
    public final byte a;
    public final qw0 b;

    public pw0(qw0 qw0Var, byte b) {
        this.a = b;
        this.b = qw0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qw0 qw0Var = this.b;
        switch (b) {
            case 0:
                cx0 cx0Var = qw0Var.e;
                hx0 hx0Var = cx0Var.U;
                if (hx0Var != null) {
                    cx0Var.h = false;
                    hx0Var.B(false, null);
                    return;
                }
                return;
            case 1:
                cx0 cx0Var2 = qw0Var.e;
                hx0 hx0Var2 = cx0Var2.U;
                if (hx0Var2 != null) {
                    hx0Var2.G(!cx0Var2.canGoBack(), !cx0Var2.canGoForward());
                    return;
                }
                return;
            default:
                e21.u(qw0Var.e.getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                return;
        }
    }
}
