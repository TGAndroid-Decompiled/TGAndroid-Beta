package defpackage;

import android.content.pm.PackageInfo;
import android.net.Uri;
import android.webkit.WebView;
import java.util.Set;
import java.util.WeakHashMap;
public abstract class h6f {
    public static final boolean a;
    public static final WeakHashMap b;

    static {
        Uri.parse("*");
        Uri.parse("");
        a = true;
        b = new WeakHashMap();
    }

    public static void a(WebView webView, String str, Set set, g6f g6fVar) {
        if (k6f.c.b()) {
            c(webView).a.addWebMessageListener(str, (String[]) set.toArray(new String[0]), new f11(new c89(g6fVar, (byte) 27)));
            return;
        }
        y5f.c("This method is not supported by the current version of the framework and the current WebView APK");
    }

    public static PackageInfo b() {
        return (PackageInfo) Class.forName("android.webkit.WebViewFactory").getMethod("getLoadedPackageInfo", null).invoke(null, null);
    }

    public static m6f c(WebView webView) {
        if (k6f.e.b() && a) {
            WeakHashMap weakHashMap = b;
            m6f m6fVar = (m6f) weakHashMap.get(webView);
            if (m6fVar == null) {
                m6f m6fVar2 = new m6f(l6f.a.createWebView(webView));
                weakHashMap.put(webView, m6fVar2);
                return m6fVar2;
            }
            return m6fVar;
        }
        return new m6f(l6f.a.createWebView(webView));
    }
}
