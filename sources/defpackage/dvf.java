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
public final class dvf extends WebViewClient {
    public boolean a = true;
    public boolean b;
    public final InputStream c;
    public final jvf d;

    public dvf(jvf jvfVar, InputStream inputStream) {
        this.d = jvfVar;
        this.c = inputStream;
    }

    @Override
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        lp6 lp6Var;
        String str2;
        InputStream a;
        String str3;
        lp6 lp6Var2;
        if (this.a) {
            this.a = false;
            String z2 = nm.z2(null, 2131624087);
            boolean z = y21.a;
            return new WebResourceResponse("text/html", "UTF-8", new ByteArrayInputStream(ss6.o("<script>\n", z2.replace("$DEBUG$", "true"), "\n</script>").getBytes(StandardCharsets.UTF_8)));
        }
        jvf jvfVar = this.d;
        if (str != null && str.endsWith("/index.html")) {
            str3 = "application/octet-stream";
            if (this.b) {
                fha fhaVar = jvfVar.b;
                if (fhaVar != null) {
                    lp6Var2 = (lp6) ((ArrayList) fhaVar.c).get(0);
                } else {
                    lp6Var2 = null;
                }
                if (lp6Var2 == null) {
                    return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
                }
                try {
                    a = lp6Var2.a();
                } catch (IOException e) {
                    tg4.g(e, true);
                    return new WebResourceResponse("text/plain", "utf-8", 503, "Server error", null, null);
                }
            } else {
                this.b = true;
                a = this.c;
            }
        } else {
            fha fhaVar2 = jvfVar.b;
            if (fhaVar2 != null) {
                lp6Var = (lp6) ((HashMap) fhaVar2.d).get(str);
            } else {
                lp6Var = null;
            }
            if (lp6Var == null) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            mp6 mp6Var = (mp6) lp6Var.a.get("content-type");
            if (mp6Var == null) {
                str2 = null;
            } else {
                str2 = mp6Var.a;
            }
            if (!"text/html".equalsIgnoreCase(str2) && !"text/css".equalsIgnoreCase(str2)) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            try {
                a = lp6Var.a();
                str3 = str2;
            } catch (IOException e2) {
                tg4.g(e2, true);
                return new WebResourceResponse("text/plain", "utf-8", 503, "Server error", null, null);
            }
        }
        return new WebResourceResponse(str3, null, a);
    }
}
