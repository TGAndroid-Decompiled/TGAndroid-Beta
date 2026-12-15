package defpackage;

import android.content.pm.PackageInfo;
import android.net.Uri;
import android.webkit.WebView;
import java.util.Set;
import java.util.WeakHashMap;
public abstract class bad {
    public static final boolean a;
    public static final WeakHashMap b;

    static {
        Uri.parse("*");
        Uri.parse("");
        a = true;
        b = new WeakHashMap();
    }

    public static void a(WebView webView, String str, Set set, aad aadVar) {
        if (ead.c.b()) {
            c(webView).a.addWebMessageListener(str, (String[]) set.toArray(new String[0]), new xz0(new zz8(aadVar, (byte) 23)));
            return;
        }
        nfc.g("This method is not supported by the current version of the framework and the current WebView APK");
    }

    public static PackageInfo b() {
        return (PackageInfo) Class.forName("android.webkit.WebViewFactory").getMethod("getLoadedPackageInfo", null).invoke(null, null);
    }

    public static gad c(WebView webView) {
        if (ead.e.b() && a) {
            WeakHashMap weakHashMap = b;
            gad gadVar = (gad) weakHashMap.get(webView);
            if (gadVar == null) {
                gad gadVar2 = new gad(fad.a.createWebView(webView));
                weakHashMap.put(webView, gadVar2);
                return gadVar2;
            }
            return gadVar;
        }
        return new gad(fad.a.createWebView(webView));
    }
}
