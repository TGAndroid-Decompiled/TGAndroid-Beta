package defpackage;

import android.webkit.JavascriptInterface;
public final class v7d {
    public final w7d a;

    public v7d(w7d w7dVar) {
        this.a = w7dVar;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        ul.e3(new pxc(this, str, (byte) 26));
    }
}
