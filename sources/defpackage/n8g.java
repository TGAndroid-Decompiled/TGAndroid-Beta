package defpackage;

import android.webkit.JavascriptInterface;
public final class n8g {
    public final o8g a;

    public n8g(o8g o8gVar) {
        this.a = o8gVar;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        pm.h3(new d5g(this, str, (byte) 13));
    }
}
