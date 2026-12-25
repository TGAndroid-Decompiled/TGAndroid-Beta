package defpackage;

import android.webkit.JavascriptInterface;
public final class k24 {
    public final l24 a;

    public k24(l24 l24Var) {
        this.a = l24Var;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        if ("loaded".equals(str)) {
            cn.g3(new b24(this, (byte) 2));
        }
    }
}
