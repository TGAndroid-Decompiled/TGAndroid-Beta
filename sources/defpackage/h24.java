package defpackage;

import android.webkit.JavascriptInterface;
public final class h24 {
    public final i24 a;

    public h24(i24 i24Var) {
        this.a = i24Var;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        if ("loaded".equals(str)) {
            an.h3(new g24(this, (byte) 0));
        }
    }
}
