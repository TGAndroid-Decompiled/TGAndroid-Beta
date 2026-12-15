package defpackage;

import android.content.pm.PackageInfo;
import android.net.Uri;
import android.webkit.WebView;
import java.util.Set;
import java.util.WeakHashMap;
public abstract class dad {
    public static final boolean a;
    public static final WeakHashMap b;

    static {
        Uri.parse("*");
        Uri.parse("");
        a = true;
        b = new WeakHashMap();
    }

    public static void a(WebView webView, String str, Set set, cad cadVar) {
        if (gad.c.b()) {
            c(webView).a.addWebMessageListener(str, (String[]) set.toArray(new String[0]), new xz0(new a09(cadVar, (byte) 23)));
            return;
        }
        pfc.g("This method is not supported by the current version of the framework and the current WebView APK");
    }

    public static PackageInfo b() {
        return (PackageInfo) Class.forName("android.webkit.WebViewFactory").getMethod("getLoadedPackageInfo", null).invoke(null, null);
    }

    public static iad c(WebView webView) {
        if (gad.e.b() && a) {
            WeakHashMap weakHashMap = b;
            iad iadVar = (iad) weakHashMap.get(webView);
            if (iadVar == null) {
                iad iadVar2 = new iad(had.a.createWebView(webView));
                weakHashMap.put(webView, iadVar2);
                return iadVar2;
            }
            return iadVar;
        }
        return new iad(had.a.createWebView(webView));
    }
}
