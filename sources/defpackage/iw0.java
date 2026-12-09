package defpackage;
public final class iw0 implements Runnable {
    public final byte a;
    public final jw0 b;

    public iw0(jw0 jw0Var, byte b) {
        this.a = b;
        this.b = jw0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jw0 jw0Var = this.b;
        switch (b) {
            case 0:
                vw0 vw0Var = jw0Var.e;
                zw0 zw0Var = vw0Var.R;
                if (zw0Var != null) {
                    vw0Var.h = false;
                    zw0Var.B(false, null);
                    return;
                }
                return;
            case 1:
                vw0 vw0Var2 = jw0Var.e;
                zw0 zw0Var2 = vw0Var2.R;
                if (zw0Var2 != null) {
                    zw0Var2.G(!vw0Var2.canGoBack(), !vw0Var2.canGoForward());
                    return;
                }
                return;
            default:
                v11.u(jw0Var.e.getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                return;
        }
    }
}
