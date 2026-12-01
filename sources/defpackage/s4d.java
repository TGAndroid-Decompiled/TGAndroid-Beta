package defpackage;

import android.content.pm.PackageInfo;
import android.net.Uri;
import android.webkit.WebView;
import java.util.Set;
import java.util.WeakHashMap;
public abstract class s4d {
    public static final boolean a;
    public static final WeakHashMap b;

    static {
        Uri.parse("*");
        Uri.parse("");
        a = true;
        b = new WeakHashMap();
    }

    public static void a(WebView webView, String str, Set set, r4d r4dVar) {
        if (v4d.c.b()) {
            c(webView).a.addWebMessageListener(str, (String[]) set.toArray(new String[0]), new az0(new jc9(r4dVar, (byte) 22)));
            return;
        }
        nic.f("This method is not supported by the current version of the framework and the current WebView APK");
    }

    public static PackageInfo b() {
        return (PackageInfo) Class.forName("android.webkit.WebViewFactory").getMethod("getLoadedPackageInfo", null).invoke(null, null);
    }

    public static x4d c(WebView webView) {
        if (v4d.e.b() && a) {
            WeakHashMap weakHashMap = b;
            x4d x4dVar = (x4d) weakHashMap.get(webView);
            if (x4dVar == null) {
                x4d x4dVar2 = new x4d(w4d.a.createWebView(webView));
                weakHashMap.put(webView, x4dVar2);
                return x4dVar2;
            }
            return x4dVar;
        }
        return new x4d(w4d.a.createWebView(webView));
    }
}
