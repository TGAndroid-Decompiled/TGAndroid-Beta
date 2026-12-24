package defpackage;
public final class ux0 implements Runnable {
    public final byte a;
    public final vx0 b;

    public ux0(vx0 vx0Var, byte b) {
        this.a = b;
        this.b = vx0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vx0 vx0Var = this.b;
        switch (b) {
            case 0:
                hy0 hy0Var = vx0Var.e;
                my0 my0Var = hy0Var.U;
                if (my0Var != null) {
                    hy0Var.h = false;
                    my0Var.B(false, null);
                    return;
                }
                return;
            case 1:
                hy0 hy0Var2 = vx0Var.e;
                my0 my0Var2 = hy0Var2.U;
                if (my0Var2 != null) {
                    my0Var2.G(!hy0Var2.canGoBack(), !hy0Var2.canGoForward());
                    return;
                }
                return;
            default:
                m31.u(vx0Var.e.getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                return;
        }
    }
}
