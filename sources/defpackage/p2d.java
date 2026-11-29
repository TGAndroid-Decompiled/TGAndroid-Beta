package defpackage;

import android.webkit.JavascriptInterface;
public final class p2d {
    public final q2d a;

    public p2d(q2d q2dVar) {
        this.a = q2dVar;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        hm.c3(new hzc(this, str, (byte) 11));
    }
}
