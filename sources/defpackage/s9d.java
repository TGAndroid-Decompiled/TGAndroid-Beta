package defpackage;

import android.content.pm.PackageInfo;
import android.net.Uri;
import android.webkit.WebView;
import java.util.Set;
import java.util.WeakHashMap;
public abstract class s9d {
    public static final boolean a;
    public static final WeakHashMap b;

    static {
        Uri.parse("*");
        Uri.parse("");
        a = true;
        b = new WeakHashMap();
    }

    public static void a(WebView webView, String str, Set set, r9d r9dVar) {
        if (v9d.c.b()) {
            c(webView).a.addWebMessageListener(str, (String[]) set.toArray(new String[0]), new xz0(new uz8(r9dVar, (byte) 23)));
            return;
        }
        gfc.g("This method is not supported by the current version of the framework and the current WebView APK");
    }

    public static PackageInfo b() {
        return (PackageInfo) Class.forName("android.webkit.WebViewFactory").getMethod("getLoadedPackageInfo", null).invoke(null, null);
    }

    public static x9d c(WebView webView) {
        if (v9d.e.b() && a) {
            WeakHashMap weakHashMap = b;
            x9d x9dVar = (x9d) weakHashMap.get(webView);
            if (x9dVar == null) {
                x9d x9dVar2 = new x9d(w9d.a.createWebView(webView));
                weakHashMap.put(webView, x9dVar2);
                return x9dVar2;
            }
            return x9dVar;
        }
        return new x9d(w9d.a.createWebView(webView));
    }
}
