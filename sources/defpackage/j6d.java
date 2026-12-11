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
public final class j6d extends WebViewClient {
    public boolean a = true;
    public boolean b;
    public final InputStream c;
    public final p6d d;

    public j6d(p6d p6dVar, InputStream inputStream) {
        this.d = p6dVar;
        this.c = inputStream;
    }

    @Override
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        jo6 jo6Var;
        String str2;
        InputStream a;
        String str3;
        jo6 jo6Var2;
        if (this.a) {
            this.a = false;
            String y2 = am.y2(null, 2131624070);
            boolean z = o21.a;
            return new WebResourceResponse("text/html", "UTF-8", new ByteArrayInputStream(ah4.y("<script>\n", y2.replace("$DEBUG$", "true"), "\n</script>").getBytes(StandardCharsets.UTF_8)));
        }
        p6d p6dVar = this.d;
        if (str != null && str.endsWith("/index.html")) {
            str3 = "application/octet-stream";
            if (this.b) {
                mga mgaVar = p6dVar.b;
                if (mgaVar != null) {
                    jo6Var2 = (jo6) ((ArrayList) mgaVar.c).get(0);
                } else {
                    jo6Var2 = null;
                }
                if (jo6Var2 == null) {
                    return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
                }
                try {
                    a = jo6Var2.a();
                } catch (IOException e) {
                    lf4.g(e, true);
                    return new WebResourceResponse("text/plain", "utf-8", 503, "Server error", null, null);
                }
            } else {
                this.b = true;
                a = this.c;
            }
        } else {
            mga mgaVar2 = p6dVar.b;
            if (mgaVar2 != null) {
                jo6Var = (jo6) ((HashMap) mgaVar2.d).get(str);
            } else {
                jo6Var = null;
            }
            if (jo6Var == null) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            ko6 ko6Var = (ko6) jo6Var.a.get("content-type");
            if (ko6Var == null) {
                str2 = null;
            } else {
                str2 = ko6Var.a;
            }
            if (!"text/html".equalsIgnoreCase(str2) && !"text/css".equalsIgnoreCase(str2)) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            try {
                a = jo6Var.a();
                str3 = str2;
            } catch (IOException e2) {
                lf4.g(e2, true);
                return new WebResourceResponse("text/plain", "utf-8", 503, "Server error", null, null);
            }
        }
        return new WebResourceResponse(str3, null, a);
    }
}
