package defpackage;

import android.webkit.JavascriptInterface;
public final class kx3 {
    public final lx3 a;

    public kx3(lx3 lx3Var) {
        this.a = lx3Var;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        if ("loaded".equals(str)) {
            ol.d3(new bf3(this, (byte) 28));
        }
    }
}
