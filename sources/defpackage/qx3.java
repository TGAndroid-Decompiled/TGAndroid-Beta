package defpackage;

import android.webkit.JavascriptInterface;
public final class qx3 {
    public final rx3 a;

    public qx3(rx3 rx3Var) {
        this.a = rx3Var;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        if ("loaded".equals(str)) {
            ul.e3(new hf3(this, (byte) 28));
        }
    }
}
