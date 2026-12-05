package defpackage;

import android.webkit.JavascriptInterface;
public final class mx3 {
    public final nx3 a;

    public mx3(nx3 nx3Var) {
        this.a = nx3Var;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        if ("loaded".equals(str)) {
            pl.e3(new bf3(this, (byte) 28));
        }
    }
}
