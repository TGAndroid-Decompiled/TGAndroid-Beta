package defpackage;

import android.content.pm.PackageInfo;
import android.net.Uri;
import android.webkit.WebView;
import java.util.Set;
import java.util.WeakHashMap;
public abstract class tld {
    public static final boolean a;
    public static final WeakHashMap b;

    static {
        Uri.parse("*");
        Uri.parse("");
        a = true;
        b = new WeakHashMap();
    }

    public static void a(WebView webView, String str, Set set, sld sldVar) {
        if (wld.c.b()) {
            c(webView).a.addWebMessageListener(str, (String[]) set.toArray(new String[0]), new k11(new kkd(sldVar, (byte) 0)));
            return;
        }
        bid.c("This method is not supported by the current version of the framework and the current WebView APK");
    }

    public static PackageInfo b() {
        return (PackageInfo) Class.forName("android.webkit.WebViewFactory").getMethod("getLoadedPackageInfo", null).invoke(null, null);
    }

    public static yld c(WebView webView) {
        if (wld.e.b() && a) {
            WeakHashMap weakHashMap = b;
            yld yldVar = (yld) weakHashMap.get(webView);
            if (yldVar == null) {
                yld yldVar2 = new yld(xld.a.createWebView(webView));
                weakHashMap.put(webView, yldVar2);
                return yldVar2;
            }
            return yldVar;
        }
        return new yld(xld.a.createWebView(webView));
    }
}
