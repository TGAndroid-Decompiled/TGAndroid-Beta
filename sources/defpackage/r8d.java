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
public final class r8d extends WebViewClient {
    public boolean a = true;
    public boolean b;
    public final InputStream c;
    public final w8d d;

    public r8d(w8d w8dVar, InputStream inputStream) {
        this.d = w8dVar;
        this.c = inputStream;
    }

    @Override
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        ip6 ip6Var;
        String str2;
        InputStream a;
        String str3;
        ip6 ip6Var2;
        if (this.a) {
            this.a = false;
            String y2 = bm.y2(null, 2131624070);
            boolean z = o21.a;
            return new WebResourceResponse("text/html", "UTF-8", new ByteArrayInputStream(jo4.x("<script>\n", y2.replace("$DEBUG$", "true"), "\n</script>").getBytes(StandardCharsets.UTF_8)));
        }
        w8d w8dVar = this.d;
        if (str != null && str.endsWith("/index.html")) {
            str3 = "application/octet-stream";
            if (this.b) {
                aia aiaVar = w8dVar.b;
                if (aiaVar != null) {
                    ip6Var2 = (ip6) ((ArrayList) aiaVar.c).get(0);
                } else {
                    ip6Var2 = null;
                }
                if (ip6Var2 == null) {
                    return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
                }
                try {
                    a = ip6Var2.a();
                } catch (IOException e) {
                    cg4.g(e, true);
                    return new WebResourceResponse("text/plain", "utf-8", 503, "Server error", null, null);
                }
            } else {
                this.b = true;
                a = this.c;
            }
        } else {
            aia aiaVar2 = w8dVar.b;
            if (aiaVar2 != null) {
                ip6Var = (ip6) ((HashMap) aiaVar2.d).get(str);
            } else {
                ip6Var = null;
            }
            if (ip6Var == null) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            jp6 jp6Var = (jp6) ip6Var.a.get("content-type");
            if (jp6Var == null) {
                str2 = null;
            } else {
                str2 = jp6Var.a;
            }
            if (!"text/html".equalsIgnoreCase(str2) && !"text/css".equalsIgnoreCase(str2)) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            try {
                a = ip6Var.a();
                str3 = str2;
            } catch (IOException e2) {
                cg4.g(e2, true);
                return new WebResourceResponse("text/plain", "utf-8", 503, "Server error", null, null);
            }
        }
        return new WebResourceResponse(str3, null, a);
    }
}
