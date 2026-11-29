package defpackage;

import android.webkit.JavascriptInterface;
public final class mw3 {
    public final nw3 a;

    public mw3(nw3 nw3Var) {
        this.a = nw3Var;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        if ("loaded".equals(str)) {
            hm.c3(new ke3(this, (byte) 28));
        }
    }
}
