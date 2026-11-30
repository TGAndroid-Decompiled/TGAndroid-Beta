package defpackage;

import android.webkit.JavascriptInterface;
public final class f2d {
    public final g2d a;

    public f2d(g2d g2dVar) {
        this.a = g2dVar;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        gl.d3(new ryc(this, str, (byte) 13));
    }
}
