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
public final class u0d extends WebViewClient {
    public boolean a = true;
    public boolean b;
    public final InputStream c;
    public final z0d d;

    public u0d(z0d z0dVar, InputStream inputStream) {
        this.d = z0dVar;
        this.c = inputStream;
    }

    @Override
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        nk6 nk6Var;
        String str2;
        InputStream a;
        String str3;
        nk6 nk6Var2;
        if (this.a) {
            this.a = false;
            String v2 = hm.v2(null, 2131624069);
            boolean z = f21.a;
            return new WebResourceResponse("text/html", "UTF-8", new ByteArrayInputStream(te4.y("<script>\n", v2.replace("$DEBUG$", "true"), "\n</script>").getBytes(StandardCharsets.UTF_8)));
        }
        z0d z0dVar = this.d;
        if (str != null && str.endsWith("/index.html")) {
            str3 = "application/octet-stream";
            if (this.b) {
                t1d t1dVar = z0dVar.b;
                if (t1dVar != null) {
                    nk6Var2 = (nk6) ((ArrayList) t1dVar.c).get(0);
                } else {
                    nk6Var2 = null;
                }
                if (nk6Var2 == null) {
                    return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
                }
                try {
                    a = nk6Var2.a();
                } catch (IOException e) {
                    fd4.g(e, true);
                    return new WebResourceResponse("text/plain", "utf-8", 503, "Server error", null, null);
                }
            } else {
                this.b = true;
                a = this.c;
            }
        } else {
            t1d t1dVar2 = z0dVar.b;
            if (t1dVar2 != null) {
                nk6Var = (nk6) ((HashMap) t1dVar2.d).get(str);
            } else {
                nk6Var = null;
            }
            if (nk6Var == null) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            ok6 ok6Var = (ok6) nk6Var.a.get("content-type");
            if (ok6Var == null) {
                str2 = null;
            } else {
                str2 = ok6Var.a;
            }
            if (!"text/html".equalsIgnoreCase(str2) && !"text/css".equalsIgnoreCase(str2)) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            try {
                a = nk6Var.a();
                str3 = str2;
            } catch (IOException e2) {
                fd4.g(e2, true);
                return new WebResourceResponse("text/plain", "utf-8", 503, "Server error", null, null);
            }
        }
        return new WebResourceResponse(str3, null, a);
    }
}
