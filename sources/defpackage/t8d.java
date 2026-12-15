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
public final class t8d extends WebViewClient {
    public boolean a = true;
    public boolean b;
    public final InputStream c;
    public final y8d d;

    public t8d(y8d y8dVar, InputStream inputStream) {
        this.d = y8dVar;
        this.c = inputStream;
    }

    @Override
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        kp6 kp6Var;
        String str2;
        InputStream a;
        String str3;
        kp6 kp6Var2;
        if (this.a) {
            this.a = false;
            String y2 = bm.y2(null, 2131624070);
            boolean z = o21.a;
            return new WebResourceResponse("text/html", "UTF-8", new ByteArrayInputStream(jo4.x("<script>\n", y2.replace("$DEBUG$", "true"), "\n</script>").getBytes(StandardCharsets.UTF_8)));
        }
        y8d y8dVar = this.d;
        if (str != null && str.endsWith("/index.html")) {
            str3 = "application/octet-stream";
            if (this.b) {
                cia ciaVar = y8dVar.b;
                if (ciaVar != null) {
                    kp6Var2 = (kp6) ((ArrayList) ciaVar.c).get(0);
                } else {
                    kp6Var2 = null;
                }
                if (kp6Var2 == null) {
                    return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
                }
                try {
                    a = kp6Var2.a();
                } catch (IOException e) {
                    cg4.g(e, true);
                    return new WebResourceResponse("text/plain", "utf-8", 503, "Server error", null, null);
                }
            } else {
                this.b = true;
                a = this.c;
            }
        } else {
            cia ciaVar2 = y8dVar.b;
            if (ciaVar2 != null) {
                kp6Var = (kp6) ((HashMap) ciaVar2.d).get(str);
            } else {
                kp6Var = null;
            }
            if (kp6Var == null) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            lp6 lp6Var = (lp6) kp6Var.a.get("content-type");
            if (lp6Var == null) {
                str2 = null;
            } else {
                str2 = lp6Var.a;
            }
            if (!"text/html".equalsIgnoreCase(str2) && !"text/css".equalsIgnoreCase(str2)) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            try {
                a = kp6Var.a();
                str3 = str2;
            } catch (IOException e2) {
                cg4.g(e2, true);
                return new WebResourceResponse("text/plain", "utf-8", 503, "Server error", null, null);
            }
        }
        return new WebResourceResponse(str3, null, a);
    }
}
