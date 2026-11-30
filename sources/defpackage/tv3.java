package defpackage;

import android.webkit.JavascriptInterface;
public final class tv3 {
    public final uv3 a;

    public tv3(uv3 uv3Var) {
        this.a = uv3Var;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        if ("loaded".equals(str)) {
            hl.d3(new lh3(this, (byte) 26));
        }
    }
}
