package defpackage;

import android.content.pm.PackageInfo;
import android.net.Uri;
import android.webkit.WebView;
import java.util.Set;
import java.util.WeakHashMap;
public abstract class n4d {
    public static final boolean a;
    public static final WeakHashMap b;

    static {
        Uri.parse("*");
        Uri.parse("");
        a = true;
        b = new WeakHashMap();
    }

    public static void a(WebView webView, String str, Set set, m4d m4dVar) {
        if (q4d.c.b()) {
            c(webView).a.addWebMessageListener(str, (String[]) set.toArray(new String[0]), new az0(new fc9(m4dVar, (byte) 22)));
            return;
        }
        hic.f("This method is not supported by the current version of the framework and the current WebView APK");
    }

    public static PackageInfo b() {
        return (PackageInfo) Class.forName("android.webkit.WebViewFactory").getMethod("getLoadedPackageInfo", null).invoke(null, null);
    }

    public static s4d c(WebView webView) {
        if (q4d.e.b() && a) {
            WeakHashMap weakHashMap = b;
            s4d s4dVar = (s4d) weakHashMap.get(webView);
            if (s4dVar == null) {
                s4d s4dVar2 = new s4d(r4d.a.createWebView(webView));
                weakHashMap.put(webView, s4dVar2);
                return s4dVar2;
            }
            return s4dVar;
        }
        return new s4d(r4d.a.createWebView(webView));
    }
}
