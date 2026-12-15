package defpackage;

import android.webkit.JavascriptInterface;
public final class gy3 {
    public final hy3 a;

    public gy3(hy3 hy3Var) {
        this.a = hy3Var;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        if ("loaded".equals(str)) {
            bm.f3(new xf3(this, (byte) 28));
        }
    }
}
