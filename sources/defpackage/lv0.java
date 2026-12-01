package defpackage;
public final class lv0 implements Runnable {
    public final byte a;
    public final mv0 b;

    public lv0(mv0 mv0Var, byte b) {
        this.a = b;
        this.b = mv0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mv0 mv0Var = this.b;
        switch (b) {
            case 0:
                yv0 yv0Var = mv0Var.e;
                cw0 cw0Var = yv0Var.R;
                if (cw0Var != null) {
                    yv0Var.h = false;
                    cw0Var.B(false, null);
                    return;
                }
                return;
            case 1:
                yv0 yv0Var2 = mv0Var.e;
                cw0 cw0Var2 = yv0Var2.R;
                if (cw0Var2 != null) {
                    cw0Var2.G(!yv0Var2.canGoBack(), !yv0Var2.canGoForward());
                    return;
                }
                return;
            default:
                y01.u(mv0Var.e.getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                return;
        }
    }
}
