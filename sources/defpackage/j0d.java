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
public final class j0d extends WebViewClient {
    public boolean a = true;
    public boolean b;
    public final InputStream c;
    public final o0d d;

    public j0d(o0d o0dVar, InputStream inputStream) {
        this.d = o0dVar;
        this.c = inputStream;
    }

    @Override
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        sj6 sj6Var;
        String str2;
        InputStream a;
        String str3;
        sj6 sj6Var2;
        if (this.a) {
            this.a = false;
            String w2 = gl.w2(null, 2131624069);
            boolean z = g11.a;
            return new WebResourceResponse("text/html", "UTF-8", new ByteArrayInputStream(me4.y("<script>\n", w2.replace("$DEBUG$", "true"), "\n</script>").getBytes(StandardCharsets.UTF_8)));
        }
        o0d o0dVar = this.d;
        if (str != null && str.endsWith("/index.html")) {
            str3 = "application/octet-stream";
            if (this.b) {
                i1d i1dVar = o0dVar.b;
                if (i1dVar != null) {
                    sj6Var2 = (sj6) ((ArrayList) i1dVar.c).get(0);
                } else {
                    sj6Var2 = null;
                }
                if (sj6Var2 == null) {
                    return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
                }
                try {
                    a = sj6Var2.a();
                } catch (IOException e) {
                    yc4.g(e, true);
                    return new WebResourceResponse("text/plain", "utf-8", 503, "Server error", null, null);
                }
            } else {
                this.b = true;
                a = this.c;
            }
        } else {
            i1d i1dVar2 = o0dVar.b;
            if (i1dVar2 != null) {
                sj6Var = (sj6) ((HashMap) i1dVar2.d).get(str);
            } else {
                sj6Var = null;
            }
            if (sj6Var == null) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            tj6 tj6Var = (tj6) sj6Var.a.get("content-type");
            if (tj6Var == null) {
                str2 = null;
            } else {
                str2 = tj6Var.a;
            }
            if (!"text/html".equalsIgnoreCase(str2) && !"text/css".equalsIgnoreCase(str2)) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            try {
                a = sj6Var.a();
                str3 = str2;
            } catch (IOException e2) {
                yc4.g(e2, true);
                return new WebResourceResponse("text/plain", "utf-8", 503, "Server error", null, null);
            }
        }
        return new WebResourceResponse(str3, null, a);
    }
}
