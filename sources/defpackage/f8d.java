package defpackage;

import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
public final class f8d extends WebViewClient {
    public boolean a = true;
    public boolean b;
    public final InputStream c;
    public final l8d d;

    public f8d(l8d l8dVar, InputStream inputStream) {
        this.d = l8dVar;
        this.c = inputStream;
    }

    @Override
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        fp6 fp6Var;
        String str2;
        InputStream a;
        String str3;
        fp6 fp6Var2;
        if (this.a) {
            this.a = false;
            String y2 = bm.y2(null, 2131624070);
            boolean z = o21.a;
            return new WebResourceResponse("text/html", "UTF-8", new ByteArrayInputStream(go4.x("<script>\n", y2.replace("$DEBUG$", "true"), "\n</script>").getBytes(StandardCharsets.UTF_8)));
        }
        l8d l8dVar = this.d;
        if (str != null && str.endsWith("/index.html")) {
            str3 = "application/octet-stream";
            if (this.b) {
                wha whaVar = l8dVar.b;
                if (whaVar != null) {
                    fp6Var2 = (fp6) ((ArrayList) whaVar.c).get(0);
                } else {
                    fp6Var2 = null;
                }
                if (fp6Var2 == null) {
                    return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
                }
                try {
                    a = fp6Var2.a();
                } catch (IOException e) {
                    zf4.g(e, true);
                    return new WebResourceResponse("text/plain", "utf-8", 503, "Server error", null, null);
                }
            } else {
                this.b = true;
                a = this.c;
            }
        } else {
            wha whaVar2 = l8dVar.b;
            if (whaVar2 != null) {
                fp6Var = (fp6) ((HashMap) whaVar2.d).get(str);
            } else {
                fp6Var = null;
            }
            if (fp6Var == null) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            gp6 gp6Var = (gp6) fp6Var.a.get("content-type");
            if (gp6Var == null) {
                str2 = null;
            } else {
                str2 = gp6Var.a;
            }
            if (!"text/html".equalsIgnoreCase(str2) && !"text/css".equalsIgnoreCase(str2)) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            try {
                a = fp6Var.a();
                str3 = str2;
            } catch (IOException e2) {
                zf4.g(e2, true);
                return new WebResourceResponse("text/plain", "utf-8", 503, "Server error", null, null);
            }
        }
        return new WebResourceResponse(str3, null, a);
    }
}
