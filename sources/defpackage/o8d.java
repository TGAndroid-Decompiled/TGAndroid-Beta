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
public final class o8d extends WebViewClient {
    public boolean a = true;
    public boolean b;
    public final InputStream c;
    public final u8d d;

    public o8d(u8d u8dVar, InputStream inputStream) {
        this.d = u8dVar;
        this.c = inputStream;
    }

    @Override
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        hp6 hp6Var;
        String str2;
        InputStream a;
        String str3;
        hp6 hp6Var2;
        if (this.a) {
            this.a = false;
            String y2 = bm.y2(null, 2131624070);
            boolean z = o21.a;
            return new WebResourceResponse("text/html", "UTF-8", new ByteArrayInputStream(io4.x("<script>\n", y2.replace("$DEBUG$", "true"), "\n</script>").getBytes(StandardCharsets.UTF_8)));
        }
        u8d u8dVar = this.d;
        if (str != null && str.endsWith("/index.html")) {
            str3 = "application/octet-stream";
            if (this.b) {
                zha zhaVar = u8dVar.b;
                if (zhaVar != null) {
                    hp6Var2 = (hp6) ((ArrayList) zhaVar.c).get(0);
                } else {
                    hp6Var2 = null;
                }
                if (hp6Var2 == null) {
                    return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
                }
                try {
                    a = hp6Var2.a();
                } catch (IOException e) {
                    bg4.g(e, true);
                    return new WebResourceResponse("text/plain", "utf-8", 503, "Server error", null, null);
                }
            } else {
                this.b = true;
                a = this.c;
            }
        } else {
            zha zhaVar2 = u8dVar.b;
            if (zhaVar2 != null) {
                hp6Var = (hp6) ((HashMap) zhaVar2.d).get(str);
            } else {
                hp6Var = null;
            }
            if (hp6Var == null) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            ip6 ip6Var = (ip6) hp6Var.a.get("content-type");
            if (ip6Var == null) {
                str2 = null;
            } else {
                str2 = ip6Var.a;
            }
            if (!"text/html".equalsIgnoreCase(str2) && !"text/css".equalsIgnoreCase(str2)) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            try {
                a = hp6Var.a();
                str3 = str2;
            } catch (IOException e2) {
                bg4.g(e2, true);
                return new WebResourceResponse("text/plain", "utf-8", 503, "Server error", null, null);
            }
        }
        return new WebResourceResponse(str3, null, a);
    }
}
