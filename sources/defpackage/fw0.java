package defpackage;
public final class fw0 implements Runnable {
    public final byte a;
    public final gw0 b;

    public fw0(gw0 gw0Var, byte b) {
        this.a = b;
        this.b = gw0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gw0 gw0Var = this.b;
        switch (b) {
            case 0:
                sw0 sw0Var = gw0Var.e;
                ww0 ww0Var = sw0Var.U;
                if (ww0Var != null) {
                    sw0Var.h = false;
                    ww0Var.B(false, null);
                    return;
                }
                return;
            case 1:
                sw0 sw0Var2 = gw0Var.e;
                ww0 ww0Var2 = sw0Var2.U;
                if (ww0Var2 != null) {
                    ww0Var2.G(!sw0Var2.canGoBack(), !sw0Var2.canGoForward());
                    return;
                }
                return;
            default:
                j4h.u(gw0Var.e.getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                return;
        }
    }
}
