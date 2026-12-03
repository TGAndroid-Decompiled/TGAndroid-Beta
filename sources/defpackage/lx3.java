package defpackage;

import android.webkit.JavascriptInterface;
public final class lx3 {
    public final mx3 a;

    public lx3(mx3 mx3Var) {
        this.a = mx3Var;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        if ("loaded".equals(str)) {
            pl.e3(new cf3(this, (byte) 28));
        }
    }
}
