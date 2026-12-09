package defpackage;

import android.content.pm.PackageInfo;
import android.net.Uri;
import android.webkit.WebView;
import java.util.Set;
import java.util.WeakHashMap;
public abstract class g8d {
    public static final boolean a;
    public static final WeakHashMap b;

    static {
        Uri.parse("*");
        Uri.parse("");
        a = true;
        b = new WeakHashMap();
    }

    public static void a(WebView webView, String str, Set set, f8d f8dVar) {
        if (j8d.c.b()) {
            c(webView).a.addWebMessageListener(str, (String[]) set.toArray(new String[0]), new xz0(new sm9(f8dVar, (byte) 20)));
            return;
        }
        ffc.f("This method is not supported by the current version of the framework and the current WebView APK");
    }

    public static PackageInfo b() {
        return (PackageInfo) Class.forName("android.webkit.WebViewFactory").getMethod("getLoadedPackageInfo", null).invoke(null, null);
    }

    public static l8d c(WebView webView) {
        if (j8d.e.b() && a) {
            WeakHashMap weakHashMap = b;
            l8d l8dVar = (l8d) weakHashMap.get(webView);
            if (l8dVar == null) {
                l8d l8dVar2 = new l8d(k8d.a.createWebView(webView));
                weakHashMap.put(webView, l8dVar2);
                return l8dVar2;
            }
            return l8dVar;
        }
        return new l8d(k8d.a.createWebView(webView));
    }
}
