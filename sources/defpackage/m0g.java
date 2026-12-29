package defpackage;

import android.content.pm.PackageInfo;
import android.net.Uri;
import android.webkit.WebView;
import java.util.Set;
import java.util.WeakHashMap;
public abstract class m0g {
    public static final boolean a;
    public static final WeakHashMap b;

    static {
        Uri.parse("*");
        Uri.parse("");
        a = true;
        b = new WeakHashMap();
    }

    public static void a(WebView webView, String str, Set set, l0g l0gVar) {
        if (p0g.c.b()) {
            c(webView).a.addWebMessageListener(str, (String[]) set.toArray(new String[0]), new e01(new h39(l0gVar, (byte) 24)));
            return;
        }
        xwf.c("This method is not supported by the current version of the framework and the current WebView APK");
    }

    public static PackageInfo b() {
        return (PackageInfo) Class.forName("android.webkit.WebViewFactory").getMethod("getLoadedPackageInfo", null).invoke(null, null);
    }

    public static r0g c(WebView webView) {
        if (p0g.e.b() && a) {
            WeakHashMap weakHashMap = b;
            r0g r0gVar = (r0g) weakHashMap.get(webView);
            if (r0gVar == null) {
                r0g r0gVar2 = new r0g(q0g.a.createWebView(webView));
                weakHashMap.put(webView, r0gVar2);
                return r0gVar2;
            }
            return r0gVar;
        }
        return new r0g(q0g.a.createWebView(webView));
    }
}
