package defpackage;

import android.content.pm.PackageInfo;
import android.net.Uri;
import android.webkit.WebView;
import java.util.Set;
import java.util.WeakHashMap;
public abstract class bnd {
    public static final boolean a;
    public static final WeakHashMap b;

    static {
        Uri.parse("*");
        Uri.parse("");
        a = true;
        b = new WeakHashMap();
    }

    public static void a(WebView webView, String str, Set set, and andVar) {
        if (end.c.b()) {
            c(webView).a.addWebMessageListener(str, (String[]) set.toArray(new String[0]), new l11(new tld(andVar, (byte) 0)));
            return;
        }
        yid.d("This method is not supported by the current version of the framework and the current WebView APK");
    }

    public static PackageInfo b() {
        return (PackageInfo) Class.forName("android.webkit.WebViewFactory").getMethod("getLoadedPackageInfo", null).invoke(null, null);
    }

    public static gnd c(WebView webView) {
        if (end.e.b() && a) {
            WeakHashMap weakHashMap = b;
            gnd gndVar = (gnd) weakHashMap.get(webView);
            if (gndVar == null) {
                gnd gndVar2 = new gnd(fnd.a.createWebView(webView));
                weakHashMap.put(webView, gndVar2);
                return gndVar2;
            }
            return gndVar;
        }
        return new gnd(fnd.a.createWebView(webView));
    }
}
