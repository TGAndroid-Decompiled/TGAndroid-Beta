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
public final class azf extends WebViewClient {
    public boolean a = true;
    public boolean b;
    public final InputStream c;
    public final fzf d;

    public azf(fzf fzfVar, InputStream inputStream) {
        this.d = fzfVar;
        this.c = inputStream;
    }

    @Override
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        gq6 gq6Var;
        String str2;
        InputStream a;
        String str3;
        gq6 gq6Var2;
        if (this.a) {
            this.a = false;
            String z2 = nm.z2(null, 2131624087);
            boolean z = z21.a;
            return new WebResourceResponse("text/html", "UTF-8", new ByteArrayInputStream(zt6.o("<script>\n", z2.replace("$DEBUG$", "true"), "\n</script>").getBytes(StandardCharsets.UTF_8)));
        }
        fzf fzfVar = this.d;
        if (str != null && str.endsWith("/index.html")) {
            str3 = "application/octet-stream";
            if (this.b) {
                zia ziaVar = fzfVar.b;
                if (ziaVar != null) {
                    gq6Var2 = (gq6) ((ArrayList) ziaVar.c).get(0);
                } else {
                    gq6Var2 = null;
                }
                if (gq6Var2 == null) {
                    return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
                }
                try {
                    a = gq6Var2.a();
                } catch (IOException e) {
                    ug4.g(e, true);
                    return new WebResourceResponse("text/plain", "utf-8", 503, "Server error", null, null);
                }
            } else {
                this.b = true;
                a = this.c;
            }
        } else {
            zia ziaVar2 = fzfVar.b;
            if (ziaVar2 != null) {
                gq6Var = (gq6) ((HashMap) ziaVar2.d).get(str);
            } else {
                gq6Var = null;
            }
            if (gq6Var == null) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            hq6 hq6Var = (hq6) gq6Var.a.get("content-type");
            if (hq6Var == null) {
                str2 = null;
            } else {
                str2 = hq6Var.a;
            }
            if (!"text/html".equalsIgnoreCase(str2) && !"text/css".equalsIgnoreCase(str2)) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            try {
                a = gq6Var.a();
                str3 = str2;
            } catch (IOException e2) {
                ug4.g(e2, true);
                return new WebResourceResponse("text/plain", "utf-8", 503, "Server error", null, null);
            }
        }
        return new WebResourceResponse(str3, null, a);
    }
}
