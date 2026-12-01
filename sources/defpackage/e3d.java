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
public final class e3d extends WebViewClient {
    public boolean a = true;
    public boolean b;
    public final InputStream c;
    public final j3d d;

    public e3d(j3d j3dVar, InputStream inputStream) {
        this.d = j3dVar;
        this.c = inputStream;
    }

    @Override
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        ul6 ul6Var;
        String str2;
        InputStream a;
        String str3;
        ul6 ul6Var2;
        if (this.a) {
            this.a = false;
            String w2 = gl.w2(null, 2131624069);
            boolean z = r11.a;
            return new WebResourceResponse("text/html", "UTF-8", new ByteArrayInputStream(sw6.o("<script>\n", w2.replace("$DEBUG$", "true"), "\n</script>").getBytes(StandardCharsets.UTF_8)));
        }
        j3d j3dVar = this.d;
        if (str != null && str.endsWith("/index.html")) {
            str3 = "application/octet-stream";
            if (this.b) {
                d4d d4dVar = j3dVar.b;
                if (d4dVar != null) {
                    ul6Var2 = (ul6) ((ArrayList) d4dVar.c).get(0);
                } else {
                    ul6Var2 = null;
                }
                if (ul6Var2 == null) {
                    return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
                }
                try {
                    a = ul6Var2.a();
                } catch (IOException e) {
                    ae4.g(e, true);
                    return new WebResourceResponse("text/plain", "utf-8", 503, "Server error", null, null);
                }
            } else {
                this.b = true;
                a = this.c;
            }
        } else {
            d4d d4dVar2 = j3dVar.b;
            if (d4dVar2 != null) {
                ul6Var = (ul6) ((HashMap) d4dVar2.d).get(str);
            } else {
                ul6Var = null;
            }
            if (ul6Var == null) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            vl6 vl6Var = (vl6) ul6Var.a.get("content-type");
            if (vl6Var == null) {
                str2 = null;
            } else {
                str2 = vl6Var.a;
            }
            if (!"text/html".equalsIgnoreCase(str2) && !"text/css".equalsIgnoreCase(str2)) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            try {
                a = ul6Var.a();
                str3 = str2;
            } catch (IOException e2) {
                ae4.g(e2, true);
                return new WebResourceResponse("text/plain", "utf-8", 503, "Server error", null, null);
            }
        }
        return new WebResourceResponse(str3, null, a);
    }
}
