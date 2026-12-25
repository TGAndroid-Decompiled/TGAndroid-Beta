package defpackage;

import android.webkit.JavascriptInterface;
public final class cmd {
    public final dmd a;

    public cmd(dmd dmdVar) {
        this.a = dmdVar;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        cn.g3(new xjd(this, str, (byte) 7));
    }
}
