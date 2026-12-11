package defpackage;
public final class hw0 implements Runnable {
    public final byte a;
    public final iw0 b;

    public hw0(iw0 iw0Var, byte b) {
        this.a = b;
        this.b = iw0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        iw0 iw0Var = this.b;
        switch (b) {
            case 0:
                uw0 uw0Var = iw0Var.e;
                zw0 zw0Var = uw0Var.R;
                if (zw0Var != null) {
                    uw0Var.h = false;
                    zw0Var.B(false, null);
                    return;
                }
                return;
            case 1:
                uw0 uw0Var2 = iw0Var.e;
                zw0 zw0Var2 = uw0Var2.R;
                if (zw0Var2 != null) {
                    zw0Var2.G(!uw0Var2.canGoBack(), !uw0Var2.canGoForward());
                    return;
                }
                return;
            default:
                v11.u(iw0Var.e.getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                return;
        }
    }
}
