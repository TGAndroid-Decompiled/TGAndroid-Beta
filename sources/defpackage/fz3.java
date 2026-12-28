package defpackage;

import android.webkit.JavascriptInterface;
public final class fz3 {
    public final gz3 a;

    public fz3(gz3 gz3Var) {
        this.a = gz3Var;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        if ("loaded".equals(str)) {
            nm.h3(new wy3(this, (byte) 2));
        }
    }
}
