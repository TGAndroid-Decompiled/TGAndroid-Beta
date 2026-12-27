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
public final class u4f extends WebViewClient {
    public boolean a = true;
    public boolean b;
    public final InputStream c;
    public final z4f d;

    public u4f(z4f z4fVar, InputStream inputStream) {
        this.d = z4fVar;
        this.c = inputStream;
    }

    @Override
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        tv6 tv6Var;
        String str2;
        InputStream a;
        String str3;
        tv6 tv6Var2;
        if (this.a) {
            this.a = false;
            String z2 = an.z2(null, 2131624087);
            boolean z = a41.a;
            return new WebResourceResponse("text/html", "UTF-8", new ByteArrayInputStream(qz6.n("<script>\n", z2.replace("$DEBUG$", "true"), "\n</script>").getBytes(StandardCharsets.UTF_8)));
        }
        z4f z4fVar = this.d;
        if (str != null && str.endsWith("/index.html")) {
            str3 = "application/octet-stream";
            if (this.b) {
                t5f t5fVar = z4fVar.b;
                if (t5fVar != null) {
                    tv6Var2 = (tv6) ((ArrayList) t5fVar.c).get(0);
                } else {
                    tv6Var2 = null;
                }
                if (tv6Var2 == null) {
                    return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
                }
                try {
                    a = tv6Var2.a();
                } catch (IOException e) {
                    mk4.g(e, true);
                    return new WebResourceResponse("text/plain", "utf-8", 503, "Server error", null, null);
                }
            } else {
                this.b = true;
                a = this.c;
            }
        } else {
            t5f t5fVar2 = z4fVar.b;
            if (t5fVar2 != null) {
                tv6Var = (tv6) ((HashMap) t5fVar2.d).get(str);
            } else {
                tv6Var = null;
            }
            if (tv6Var == null) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            uv6 uv6Var = (uv6) tv6Var.a.get("content-type");
            if (uv6Var == null) {
                str2 = null;
            } else {
                str2 = uv6Var.a;
            }
            if (!"text/html".equalsIgnoreCase(str2) && !"text/css".equalsIgnoreCase(str2)) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            try {
                a = tv6Var.a();
                str3 = str2;
            } catch (IOException e2) {
                mk4.g(e2, true);
                return new WebResourceResponse("text/plain", "utf-8", 503, "Server error", null, null);
            }
        }
        return new WebResourceResponse(str3, null, a);
    }
}
