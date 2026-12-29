package defpackage;

import android.webkit.JavascriptInterface;
public final class gz3 {
    public final hz3 a;

    public gz3(hz3 hz3Var) {
        this.a = hz3Var;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        if ("loaded".equals(str)) {
            nm.h3(new xy3(this, (byte) 2));
        }
    }
}
