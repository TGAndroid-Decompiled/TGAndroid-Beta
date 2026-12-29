package defpackage;

import android.webkit.JavascriptInterface;
public final class v0g {
    public final w0g a;

    public v0g(w0g w0gVar) {
        this.a = w0gVar;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        nm.h3(new jxf(this, str, (byte) 13));
    }
}
