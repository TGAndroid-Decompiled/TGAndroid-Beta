package defpackage;

import android.webkit.JavascriptInterface;
public final class b5d {
    public final c5d a;

    public b5d(c5d c5dVar) {
        this.a = c5dVar;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        gl.d3(new vyc(this, str, (byte) 15));
    }
}
