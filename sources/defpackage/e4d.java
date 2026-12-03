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
public final class e4d extends WebViewClient {
    public boolean a = true;
    public boolean b;
    public final InputStream c;
    public final j4d d;

    public e4d(j4d j4dVar, InputStream inputStream) {
        this.d = j4dVar;
        this.c = inputStream;
    }

    @Override
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        pm6 pm6Var;
        String str2;
        InputStream a;
        String str3;
        pm6 pm6Var2;
        if (this.a) {
            this.a = false;
            String x2 = pl.x2(null, 2131624069);
            boolean z = e21.a;
            return new WebResourceResponse("text/html", "UTF-8", new ByteArrayInputStream(en4.x("<script>\n", x2.replace("$DEBUG$", "true"), "\n</script>").getBytes(StandardCharsets.UTF_8)));
        }
        j4d j4dVar = this.d;
        if (str != null && str.endsWith("/index.html")) {
            str3 = "application/octet-stream";
            if (this.b) {
                d5d d5dVar = j4dVar.b;
                if (d5dVar != null) {
                    pm6Var2 = (pm6) ((ArrayList) d5dVar.c).get(0);
                } else {
                    pm6Var2 = null;
                }
                if (pm6Var2 == null) {
                    return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
                }
                try {
                    a = pm6Var2.a();
                } catch (IOException e) {
                    ve4.g(e, true);
                    return new WebResourceResponse("text/plain", "utf-8", 503, "Server error", null, null);
                }
            } else {
                this.b = true;
                a = this.c;
            }
        } else {
            d5d d5dVar2 = j4dVar.b;
            if (d5dVar2 != null) {
                pm6Var = (pm6) ((HashMap) d5dVar2.d).get(str);
            } else {
                pm6Var = null;
            }
            if (pm6Var == null) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            qm6 qm6Var = (qm6) pm6Var.a.get("content-type");
            if (qm6Var == null) {
                str2 = null;
            } else {
                str2 = qm6Var.a;
            }
            if (!"text/html".equalsIgnoreCase(str2) && !"text/css".equalsIgnoreCase(str2)) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            try {
                a = pm6Var.a();
                str3 = str2;
            } catch (IOException e2) {
                ve4.g(e2, true);
                return new WebResourceResponse("text/plain", "utf-8", 503, "Server error", null, null);
            }
        }
        return new WebResourceResponse(str3, null, a);
    }
}
