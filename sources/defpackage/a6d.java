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
public final class a6d extends WebViewClient {
    public boolean a = true;
    public boolean b;
    public final InputStream c;
    public final f6d d;

    public a6d(f6d f6dVar, InputStream inputStream) {
        this.d = f6dVar;
        this.c = inputStream;
    }

    @Override
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        en6 en6Var;
        String str2;
        InputStream a;
        String str3;
        en6 en6Var2;
        if (this.a) {
            this.a = false;
            String x2 = ul.x2(null, 2131624070);
            boolean z = j21.a;
            return new WebResourceResponse("text/html", "UTF-8", new ByteArrayInputStream(xg4.y("<script>\n", x2.replace("$DEBUG$", "true"), "\n</script>").getBytes(StandardCharsets.UTF_8)));
        }
        f6d f6dVar = this.d;
        if (str != null && str.endsWith("/index.html")) {
            str3 = "application/octet-stream";
            if (this.b) {
                z6d z6dVar = f6dVar.b;
                if (z6dVar != null) {
                    en6Var2 = (en6) ((ArrayList) z6dVar.c).get(0);
                } else {
                    en6Var2 = null;
                }
                if (en6Var2 == null) {
                    return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
                }
                try {
                    a = en6Var2.a();
                } catch (IOException e) {
                    if4.g(e, true);
                    return new WebResourceResponse("text/plain", "utf-8", 503, "Server error", null, null);
                }
            } else {
                this.b = true;
                a = this.c;
            }
        } else {
            z6d z6dVar2 = f6dVar.b;
            if (z6dVar2 != null) {
                en6Var = (en6) ((HashMap) z6dVar2.d).get(str);
            } else {
                en6Var = null;
            }
            if (en6Var == null) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            fn6 fn6Var = (fn6) en6Var.a.get("content-type");
            if (fn6Var == null) {
                str2 = null;
            } else {
                str2 = fn6Var.a;
            }
            if (!"text/html".equalsIgnoreCase(str2) && !"text/css".equalsIgnoreCase(str2)) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            try {
                a = en6Var.a();
                str3 = str2;
            } catch (IOException e2) {
                if4.g(e2, true);
                return new WebResourceResponse("text/plain", "utf-8", 503, "Server error", null, null);
            }
        }
        return new WebResourceResponse(str3, null, a);
    }
}
