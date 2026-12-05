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
public final class t5d extends WebViewClient {
    public boolean a = true;
    public boolean b;
    public final InputStream c;
    public final y5d d;

    public t5d(y5d y5dVar, InputStream inputStream) {
        this.d = y5dVar;
        this.c = inputStream;
    }

    @Override
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        zm6 zm6Var;
        String str2;
        InputStream a;
        String str3;
        zm6 zm6Var2;
        if (this.a) {
            this.a = false;
            String x2 = pl.x2(null, 2131624069);
            boolean z = e21.a;
            return new WebResourceResponse("text/html", "UTF-8", new ByteArrayInputStream(wx6.o("<script>\n", x2.replace("$DEBUG$", "true"), "\n</script>").getBytes(StandardCharsets.UTF_8)));
        }
        y5d y5dVar = this.d;
        if (str != null && str.endsWith("/index.html")) {
            str3 = "application/octet-stream";
            if (this.b) {
                s6d s6dVar = y5dVar.b;
                if (s6dVar != null) {
                    zm6Var2 = (zm6) ((ArrayList) s6dVar.c).get(0);
                } else {
                    zm6Var2 = null;
                }
                if (zm6Var2 == null) {
                    return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
                }
                try {
                    a = zm6Var2.a();
                } catch (IOException e) {
                    ef4.g(e, true);
                    return new WebResourceResponse("text/plain", "utf-8", 503, "Server error", null, null);
                }
            } else {
                this.b = true;
                a = this.c;
            }
        } else {
            s6d s6dVar2 = y5dVar.b;
            if (s6dVar2 != null) {
                zm6Var = (zm6) ((HashMap) s6dVar2.d).get(str);
            } else {
                zm6Var = null;
            }
            if (zm6Var == null) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            an6 an6Var = (an6) zm6Var.a.get("content-type");
            if (an6Var == null) {
                str2 = null;
            } else {
                str2 = an6Var.a;
            }
            if (!"text/html".equalsIgnoreCase(str2) && !"text/css".equalsIgnoreCase(str2)) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            try {
                a = zm6Var.a();
                str3 = str2;
            } catch (IOException e2) {
                ef4.g(e2, true);
                return new WebResourceResponse("text/plain", "utf-8", 503, "Server error", null, null);
            }
        }
        return new WebResourceResponse(str3, null, a);
    }
}
