package defpackage;

import android.webkit.JavascriptInterface;
public final class qw3 {
    public final rw3 a;

    public qw3(rw3 rw3Var) {
        this.a = rw3Var;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        if ("loaded".equals(str)) {
            gl.d3(new ie3(this, (byte) 29));
        }
    }
}
