package defpackage;

import android.webkit.JavascriptInterface;
public final class g8d {
    public final h8d a;

    public g8d(h8d h8dVar) {
        this.a = h8dVar;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        am.f3(new m6d(this, str, (byte) 6));
    }
}
