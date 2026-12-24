package defpackage;
public final class dw0 implements Runnable {
    public final byte a;
    public final ew0 b;

    public dw0(ew0 ew0Var, byte b) {
        this.a = b;
        this.b = ew0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ew0 ew0Var = this.b;
        switch (b) {
            case 0:
                qw0 qw0Var = ew0Var.e;
                vw0 vw0Var = qw0Var.R;
                if (vw0Var != null) {
                    qw0Var.h = false;
                    vw0Var.B(false, null);
                    return;
                }
                return;
            case 1:
                qw0 qw0Var2 = ew0Var.e;
                vw0 vw0Var2 = qw0Var2.R;
                if (vw0Var2 != null) {
                    vw0Var2.G(!qw0Var2.canGoBack(), !qw0Var2.canGoForward());
                    return;
                }
                return;
            default:
                s11.u(ew0Var.e.getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                return;
        }
    }
}
