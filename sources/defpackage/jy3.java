package defpackage;

import android.webkit.JavascriptInterface;
public final class jy3 {
    public final ky3 a;

    public jy3(ky3 ky3Var) {
        this.a = ky3Var;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        if ("loaded".equals(str)) {
            bm.f3(new xf3(this, (byte) 28));
        }
    }
}
