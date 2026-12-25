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
public final class ekd extends WebViewClient {
    public boolean a = true;
    public boolean b;
    public final InputStream c;
    public final jkd d;

    public ekd(jkd jkdVar, InputStream inputStream) {
        this.d = jkdVar;
        this.c = inputStream;
    }

    @Override
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        xv6 xv6Var;
        String str2;
        InputStream a;
        String str3;
        xv6 xv6Var2;
        if (this.a) {
            this.a = false;
            String z2 = cn.z2(null, 2131624087);
            boolean z = e41.a;
            return new WebResourceResponse("text/html", "UTF-8", new ByteArrayInputStream(jz6.n("<script>\n", z2.replace("$DEBUG$", "true"), "\n</script>").getBytes(StandardCharsets.UTF_8)));
        }
        jkd jkdVar = this.d;
        if (str != null && str.endsWith("/index.html")) {
            str3 = "application/octet-stream";
            if (this.b) {
                qqa qqaVar = jkdVar.b;
                if (qqaVar != null) {
                    xv6Var2 = (xv6) ((ArrayList) qqaVar.c).get(0);
                } else {
                    xv6Var2 = null;
                }
                if (xv6Var2 == null) {
                    return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
                }
                try {
                    a = xv6Var2.a();
                } catch (IOException e) {
                    rk4.g(e, true);
                    return new WebResourceResponse("text/plain", "utf-8", 503, "Server error", null, null);
                }
            } else {
                this.b = true;
                a = this.c;
            }
        } else {
            qqa qqaVar2 = jkdVar.b;
            if (qqaVar2 != null) {
                xv6Var = (xv6) ((HashMap) qqaVar2.d).get(str);
            } else {
                xv6Var = null;
            }
            if (xv6Var == null) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            yv6 yv6Var = (yv6) xv6Var.a.get("content-type");
            if (yv6Var == null) {
                str2 = null;
            } else {
                str2 = yv6Var.a;
            }
            if (!"text/html".equalsIgnoreCase(str2) && !"text/css".equalsIgnoreCase(str2)) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            try {
                a = xv6Var.a();
                str3 = str2;
            } catch (IOException e2) {
                rk4.g(e2, true);
                return new WebResourceResponse("text/plain", "utf-8", 503, "Server error", null, null);
            }
        }
        return new WebResourceResponse(str3, null, a);
    }
}
