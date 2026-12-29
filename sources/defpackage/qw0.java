package defpackage;
public final class qw0 implements Runnable {
    public final byte a;
    public final rw0 b;

    public qw0(rw0 rw0Var, byte b) {
        this.a = b;
        this.b = rw0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rw0 rw0Var = this.b;
        switch (b) {
            case 0:
                dx0 dx0Var = rw0Var.e;
                hx0 hx0Var = dx0Var.U;
                if (hx0Var != null) {
                    dx0Var.h = false;
                    hx0Var.B(false, null);
                    return;
                }
                return;
            case 1:
                dx0 dx0Var2 = rw0Var.e;
                hx0 hx0Var2 = dx0Var2.U;
                if (hx0Var2 != null) {
                    hx0Var2.G(!dx0Var2.canGoBack(), !dx0Var2.canGoForward());
                    return;
                }
                return;
            default:
                f21.u(rw0Var.e.getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                return;
        }
    }
}
