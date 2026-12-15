package defpackage;

import android.content.pm.PackageInfo;
import android.net.Uri;
import android.webkit.WebView;
import java.util.Set;
import java.util.WeakHashMap;
public abstract class fad {
    public static final boolean a;
    public static final WeakHashMap b;

    static {
        Uri.parse("*");
        Uri.parse("");
        a = true;
        b = new WeakHashMap();
    }

    public static void a(WebView webView, String str, Set set, ead eadVar) {
        if (iad.c.b()) {
            c(webView).a.addWebMessageListener(str, (String[]) set.toArray(new String[0]), new xz0(new c09(eadVar, (byte) 23)));
            return;
        }
        rfc.g("This method is not supported by the current version of the framework and the current WebView APK");
    }

    public static PackageInfo b() {
        return (PackageInfo) Class.forName("android.webkit.WebViewFactory").getMethod("getLoadedPackageInfo", null).invoke(null, null);
    }

    public static kad c(WebView webView) {
        if (iad.e.b() && a) {
            WeakHashMap weakHashMap = b;
            kad kadVar = (kad) weakHashMap.get(webView);
            if (kadVar == null) {
                kad kadVar2 = new kad(jad.a.createWebView(webView));
                weakHashMap.put(webView, kadVar2);
                return kadVar2;
            }
            return kadVar;
        }
        return new kad(jad.a.createWebView(webView));
    }
}
