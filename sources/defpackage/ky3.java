package defpackage;

import android.webkit.JavascriptInterface;
public final class ky3 {
    public final ly3 a;

    public ky3(ly3 ly3Var) {
        this.a = ly3Var;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        if ("loaded".equals(str)) {
            bm.g3(new uf3(this, (byte) 26));
        }
    }
}
