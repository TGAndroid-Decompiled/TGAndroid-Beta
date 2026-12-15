package defpackage;

import android.webkit.JavascriptInterface;
public final class iy3 {
    public final jy3 a;

    public iy3(jy3 jy3Var) {
        this.a = jy3Var;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        if ("loaded".equals(str)) {
            bm.f3(new xf3(this, (byte) 28));
        }
    }
}
