package defpackage;

import android.content.pm.PackageInfo;
import android.net.Uri;
import android.webkit.WebView;
import java.util.Set;
import java.util.WeakHashMap;
public abstract class m7d {
    public static final boolean a;
    public static final WeakHashMap b;

    static {
        Uri.parse("*");
        Uri.parse("");
        a = true;
        b = new WeakHashMap();
    }

    public static void a(WebView webView, String str, Set set, l7d l7dVar) {
        if (p7d.c.b()) {
            c(webView).a.addWebMessageListener(str, (String[]) set.toArray(new String[0]), new sz0(new cp8(l7dVar, (byte) 27)));
            return;
        }
        lec.f("This method is not supported by the current version of the framework and the current WebView APK");
    }

    public static PackageInfo b() {
        return (PackageInfo) Class.forName("android.webkit.WebViewFactory").getMethod("getLoadedPackageInfo", null).invoke(null, null);
    }

    public static r7d c(WebView webView) {
        if (p7d.e.b() && a) {
            WeakHashMap weakHashMap = b;
            r7d r7dVar = (r7d) weakHashMap.get(webView);
            if (r7dVar == null) {
                r7d r7dVar2 = new r7d(q7d.a.createWebView(webView));
                weakHashMap.put(webView, r7dVar2);
                return r7dVar2;
            }
            return r7dVar;
        }
        return new r7d(q7d.a.createWebView(webView));
    }
}
