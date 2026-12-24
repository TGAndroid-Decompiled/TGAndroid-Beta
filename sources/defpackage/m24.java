package defpackage;

import android.webkit.JavascriptInterface;
public final class m24 {
    public final n24 a;

    public m24(n24 n24Var) {
        this.a = n24Var;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        if ("loaded".equals(str)) {
            cn.g3(new j24(this, (byte) 1));
        }
    }
}
