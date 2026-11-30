package defpackage;

import android.content.pm.PackageInfo;
import android.net.Uri;
import android.webkit.WebView;
import java.util.Set;
import java.util.WeakHashMap;
public abstract class n3d {
    public static final boolean a;
    public static final WeakHashMap b;

    static {
        Uri.parse("*");
        Uri.parse("");
        a = true;
        b = new WeakHashMap();
    }

    public static void a(WebView webView, String str, Set set, m3d m3dVar) {
        if (q3d.c.b()) {
            c(webView).a.addWebMessageListener(str, (String[]) set.toArray(new String[0]), new py0(new es8(m3dVar, (byte) 27)));
            return;
        }
        fhc.f("This method is not supported by the current version of the framework and the current WebView APK");
    }

    public static PackageInfo b() {
        return (PackageInfo) Class.forName("android.webkit.WebViewFactory").getMethod("getLoadedPackageInfo", null).invoke(null, null);
    }

    public static s3d c(WebView webView) {
        if (q3d.e.b() && a) {
            WeakHashMap weakHashMap = b;
            s3d s3dVar = (s3d) weakHashMap.get(webView);
            if (s3dVar == null) {
                s3d s3dVar2 = new s3d(r3d.a.createWebView(webView));
                weakHashMap.put(webView, s3dVar2);
                return s3dVar2;
            }
            return s3dVar;
        }
        return new s3d(r3d.a.createWebView(webView));
    }
}
