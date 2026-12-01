package defpackage;

import android.content.pm.PackageInfo;
import android.net.Uri;
import android.webkit.WebView;
import java.util.Set;
import java.util.WeakHashMap;
public abstract class q4d {
    public static final boolean a;
    public static final WeakHashMap b;

    static {
        Uri.parse("*");
        Uri.parse("");
        a = true;
        b = new WeakHashMap();
    }

    public static void a(WebView webView, String str, Set set, p4d p4dVar) {
        if (t4d.c.b()) {
            c(webView).a.addWebMessageListener(str, (String[]) set.toArray(new String[0]), new az0(new ic9(p4dVar, (byte) 22)));
            return;
        }
        kic.f("This method is not supported by the current version of the framework and the current WebView APK");
    }

    public static PackageInfo b() {
        return (PackageInfo) Class.forName("android.webkit.WebViewFactory").getMethod("getLoadedPackageInfo", null).invoke(null, null);
    }

    public static v4d c(WebView webView) {
        if (t4d.e.b() && a) {
            WeakHashMap weakHashMap = b;
            v4d v4dVar = (v4d) weakHashMap.get(webView);
            if (v4dVar == null) {
                v4d v4dVar2 = new v4d(u4d.a.createWebView(webView));
                weakHashMap.put(webView, v4dVar2);
                return v4dVar2;
            }
            return v4dVar;
        }
        return new v4d(u4d.a.createWebView(webView));
    }
}
