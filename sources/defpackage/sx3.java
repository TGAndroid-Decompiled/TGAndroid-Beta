package defpackage;

import android.webkit.JavascriptInterface;
public final class sx3 {
    public final tx3 a;

    public sx3(tx3 tx3Var) {
        this.a = tx3Var;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        if ("loaded".equals(str)) {
            am.f3(new kf3(this, (byte) 28));
        }
    }
}
