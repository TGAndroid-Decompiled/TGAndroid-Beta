package defpackage;

import android.webkit.JavascriptInterface;
public final class rw3 {
    public final sw3 a;

    public rw3(sw3 sw3Var) {
        this.a = sw3Var;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        if ("loaded".equals(str)) {
            gl.d3(new ie3(this, (byte) 27));
        }
    }
}
