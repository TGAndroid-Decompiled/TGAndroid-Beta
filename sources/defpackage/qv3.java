package defpackage;

import android.webkit.JavascriptInterface;
public final class qv3 {
    public final rv3 a;

    public qv3(rv3 rv3Var) {
        this.a = rv3Var;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        if ("loaded".equals(str)) {
            gl.d3(new ih3(this, (byte) 26));
        }
    }
}
