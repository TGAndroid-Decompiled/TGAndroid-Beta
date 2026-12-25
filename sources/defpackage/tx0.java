package defpackage;
public final class tx0 implements Runnable {
    public final byte a;
    public final ux0 b;

    public tx0(ux0 ux0Var, byte b) {
        this.a = b;
        this.b = ux0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ux0 ux0Var = this.b;
        switch (b) {
            case 0:
                gy0 gy0Var = ux0Var.e;
                ly0 ly0Var = gy0Var.U;
                if (ly0Var != null) {
                    gy0Var.h = false;
                    ly0Var.B(false, null);
                    return;
                }
                return;
            case 1:
                gy0 gy0Var2 = ux0Var.e;
                ly0 ly0Var2 = gy0Var2.U;
                if (ly0Var2 != null) {
                    ly0Var2.G(!gy0Var2.canGoBack(), !gy0Var2.canGoForward());
                    return;
                }
                return;
            default:
                k31.u(ux0Var.e.getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                return;
        }
    }
}
