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
public final class b3d extends WebViewClient {
    public boolean a = true;
    public boolean b;
    public final InputStream c;
    public final g3d d;

    public b3d(g3d g3dVar, InputStream inputStream) {
        this.d = g3dVar;
        this.c = inputStream;
    }

    @Override
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        tl6 tl6Var;
        String str2;
        InputStream a;
        String str3;
        tl6 tl6Var2;
        if (this.a) {
            this.a = false;
            String w2 = gl.w2(null, 2131624069);
            boolean z = r11.a;
            return new WebResourceResponse("text/html", "UTF-8", new ByteArrayInputStream(rw6.o("<script>\n", w2.replace("$DEBUG$", "true"), "\n</script>").getBytes(StandardCharsets.UTF_8)));
        }
        g3d g3dVar = this.d;
        if (str != null && str.endsWith("/index.html")) {
            str3 = "application/octet-stream";
            if (this.b) {
                a4d a4dVar = g3dVar.b;
                if (a4dVar != null) {
                    tl6Var2 = (tl6) ((ArrayList) a4dVar.c).get(0);
                } else {
                    tl6Var2 = null;
                }
                if (tl6Var2 == null) {
                    return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
                }
                try {
                    a = tl6Var2.a();
                } catch (IOException e) {
                    zd4.g(e, true);
                    return new WebResourceResponse("text/plain", "utf-8", 503, "Server error", null, null);
                }
            } else {
                this.b = true;
                a = this.c;
            }
        } else {
            a4d a4dVar2 = g3dVar.b;
            if (a4dVar2 != null) {
                tl6Var = (tl6) ((HashMap) a4dVar2.d).get(str);
            } else {
                tl6Var = null;
            }
            if (tl6Var == null) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            ul6 ul6Var = (ul6) tl6Var.a.get("content-type");
            if (ul6Var == null) {
                str2 = null;
            } else {
                str2 = ul6Var.a;
            }
            if (!"text/html".equalsIgnoreCase(str2) && !"text/css".equalsIgnoreCase(str2)) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            try {
                a = tl6Var.a();
                str3 = str2;
            } catch (IOException e2) {
                zd4.g(e2, true);
                return new WebResourceResponse("text/plain", "utf-8", 503, "Server error", null, null);
            }
        }
        return new WebResourceResponse(str3, null, a);
    }
}
