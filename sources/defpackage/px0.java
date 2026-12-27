package defpackage;
public final class px0 implements Runnable {
    public final byte a;
    public final qx0 b;

    public px0(qx0 qx0Var, byte b) {
        this.a = b;
        this.b = qx0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qx0 qx0Var = this.b;
        switch (b) {
            case 0:
                cy0 cy0Var = qx0Var.e;
                hy0 hy0Var = cy0Var.U;
                if (hy0Var != null) {
                    cy0Var.h = false;
                    hy0Var.B(false, null);
                    return;
                }
                return;
            case 1:
                cy0 cy0Var2 = qx0Var.e;
                hy0 hy0Var2 = cy0Var2.U;
                if (hy0Var2 != null) {
                    hy0Var2.G(!cy0Var2.canGoBack(), !cy0Var2.canGoForward());
                    return;
                }
                return;
            default:
                g31.u(qx0Var.e.getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                return;
        }
    }
}
