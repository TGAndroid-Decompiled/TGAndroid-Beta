package defpackage;

import android.webkit.JavascriptInterface;
public final class e14 {
    public final f14 a;

    public e14(f14 f14Var) {
        this.a = f14Var;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        if ("loaded".equals(str)) {
            cm.f3(new pi3(this, (byte) 27));
        }
    }
}
