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
public final class s6g extends WebViewClient {
    public boolean a = true;
    public boolean b;
    public final InputStream c;
    public final x6g d;

    public s6g(x6g x6gVar, InputStream inputStream) {
        this.d = x6gVar;
        this.c = inputStream;
    }

    @Override
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        pm6 pm6Var;
        String str2;
        InputStream a;
        String str3;
        pm6 pm6Var2;
        if (this.a) {
            this.a = false;
            String z2 = pm.z2(null, 2131624087);
            boolean z = n21.a;
            return new WebResourceResponse("text/html", "UTF-8", new ByteArrayInputStream(zo6.o("<script>\n", z2.replace("$DEBUG$", "true"), "\n</script>").getBytes(StandardCharsets.UTF_8)));
        }
        x6g x6gVar = this.d;
        if (str != null && str.endsWith("/index.html")) {
            str3 = "application/octet-stream";
            if (this.b) {
                sca scaVar = x6gVar.b;
                if (scaVar != null) {
                    pm6Var2 = (pm6) ((ArrayList) scaVar.c).get(0);
                } else {
                    pm6Var2 = null;
                }
                if (pm6Var2 == null) {
                    return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
                }
                try {
                    a = pm6Var2.a();
                } catch (IOException e) {
                    qe4.g(e, true);
                    return new WebResourceResponse("text/plain", "utf-8", 503, "Server error", null, null);
                }
            } else {
                this.b = true;
                a = this.c;
            }
        } else {
            sca scaVar2 = x6gVar.b;
            if (scaVar2 != null) {
                pm6Var = (pm6) ((HashMap) scaVar2.d).get(str);
            } else {
                pm6Var = null;
            }
            if (pm6Var == null) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            qm6 qm6Var = (qm6) pm6Var.a.get("content-type");
            if (qm6Var == null) {
                str2 = null;
            } else {
                str2 = qm6Var.a;
            }
            if (!"text/html".equalsIgnoreCase(str2) && !"text/css".equalsIgnoreCase(str2)) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            try {
                a = pm6Var.a();
                str3 = str2;
            } catch (IOException e2) {
                qe4.g(e2, true);
                return new WebResourceResponse("text/plain", "utf-8", 503, "Server error", null, null);
            }
        }
        return new WebResourceResponse(str3, null, a);
    }
}
