package defpackage;

import android.webkit.JavascriptInterface;
public final class ox3 {
    public final px3 a;

    public ox3(px3 px3Var) {
        this.a = px3Var;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        if ("loaded".equals(str)) {
            pm.h3(new qb3(this, (byte) 29));
        }
    }
}
