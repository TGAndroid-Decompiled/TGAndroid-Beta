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
public final class t6d extends WebViewClient {
    public boolean a = true;
    public boolean b;
    public final InputStream c;
    public final z6d d;

    public t6d(z6d z6dVar, InputStream inputStream) {
        this.d = z6dVar;
        this.c = inputStream;
    }

    @Override
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        ko6 ko6Var;
        String str2;
        InputStream a;
        String str3;
        ko6 ko6Var2;
        if (this.a) {
            this.a = false;
            String y2 = bm.y2(null, 2131624070);
            boolean z = o21.a;
            return new WebResourceResponse("text/html", "UTF-8", new ByteArrayInputStream(bh4.y("<script>\n", y2.replace("$DEBUG$", "true"), "\n</script>").getBytes(StandardCharsets.UTF_8)));
        }
        z6d z6dVar = this.d;
        if (str != null && str.endsWith("/index.html")) {
            str3 = "application/octet-stream";
            if (this.b) {
                uga ugaVar = z6dVar.b;
                if (ugaVar != null) {
                    ko6Var2 = (ko6) ((ArrayList) ugaVar.c).get(0);
                } else {
                    ko6Var2 = null;
                }
                if (ko6Var2 == null) {
                    return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
                }
                try {
                    a = ko6Var2.a();
                } catch (IOException e) {
                    mf4.g(e, true);
                    return new WebResourceResponse("text/plain", "utf-8", 503, "Server error", null, null);
                }
            } else {
                this.b = true;
                a = this.c;
            }
        } else {
            uga ugaVar2 = z6dVar.b;
            if (ugaVar2 != null) {
                ko6Var = (ko6) ((HashMap) ugaVar2.d).get(str);
            } else {
                ko6Var = null;
            }
            if (ko6Var == null) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            lo6 lo6Var = (lo6) ko6Var.a.get("content-type");
            if (lo6Var == null) {
                str2 = null;
            } else {
                str2 = lo6Var.a;
            }
            if (!"text/html".equalsIgnoreCase(str2) && !"text/css".equalsIgnoreCase(str2)) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            try {
                a = ko6Var.a();
                str3 = str2;
            } catch (IOException e2) {
                mf4.g(e2, true);
                return new WebResourceResponse("text/plain", "utf-8", 503, "Server error", null, null);
            }
        }
        return new WebResourceResponse(str3, null, a);
    }
}
