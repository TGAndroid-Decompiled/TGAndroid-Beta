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
public final class b2d extends WebViewClient {
    public boolean a = true;
    public boolean b;
    public final InputStream c;
    public final g2d d;

    public b2d(g2d g2dVar, InputStream inputStream) {
        this.d = g2dVar;
        this.c = inputStream;
    }

    @Override
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        wk6 wk6Var;
        String str2;
        InputStream a;
        String str3;
        wk6 wk6Var2;
        if (this.a) {
            this.a = false;
            String w2 = hl.w2(null, 2131624069);
            boolean z = g11.a;
            return new WebResourceResponse("text/html", "UTF-8", new ByteArrayInputStream(uv6.o("<script>\n", w2.replace("$DEBUG$", "true"), "\n</script>").getBytes(StandardCharsets.UTF_8)));
        }
        g2d g2dVar = this.d;
        if (str != null && str.endsWith("/index.html")) {
            str3 = "application/octet-stream";
            if (this.b) {
                a3d a3dVar = g2dVar.b;
                if (a3dVar != null) {
                    wk6Var2 = (wk6) ((ArrayList) a3dVar.c).get(0);
                } else {
                    wk6Var2 = null;
                }
                if (wk6Var2 == null) {
                    return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
                }
                try {
                    a = wk6Var2.a();
                } catch (IOException e) {
                    ed4.g(e, true);
                    return new WebResourceResponse("text/plain", "utf-8", 503, "Server error", null, null);
                }
            } else {
                this.b = true;
                a = this.c;
            }
        } else {
            a3d a3dVar2 = g2dVar.b;
            if (a3dVar2 != null) {
                wk6Var = (wk6) ((HashMap) a3dVar2.d).get(str);
            } else {
                wk6Var = null;
            }
            if (wk6Var == null) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            xk6 xk6Var = (xk6) wk6Var.a.get("content-type");
            if (xk6Var == null) {
                str2 = null;
            } else {
                str2 = xk6Var.a;
            }
            if (!"text/html".equalsIgnoreCase(str2) && !"text/css".equalsIgnoreCase(str2)) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            try {
                a = wk6Var.a();
                str3 = str2;
            } catch (IOException e2) {
                ed4.g(e2, true);
                return new WebResourceResponse("text/plain", "utf-8", 503, "Server error", null, null);
            }
        }
        return new WebResourceResponse(str3, null, a);
    }
}
