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
public final class nld extends WebViewClient {
    public boolean a = true;
    public boolean b;
    public final InputStream c;
    public final sld d;

    public nld(sld sldVar, InputStream inputStream) {
        this.d = sldVar;
        this.c = inputStream;
    }

    @Override
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        aw6 aw6Var;
        String str2;
        InputStream a;
        String str3;
        aw6 aw6Var2;
        if (this.a) {
            this.a = false;
            String z2 = cn.z2(null, 2131624087);
            boolean z = g41.a;
            return new WebResourceResponse("text/html", "UTF-8", new ByteArrayInputStream(yz6.m("<script>\n", z2.replace("$DEBUG$", "true"), "\n</script>").getBytes(StandardCharsets.UTF_8)));
        }
        sld sldVar = this.d;
        if (str != null && str.endsWith("/index.html")) {
            str3 = "application/octet-stream";
            if (this.b) {
                qra qraVar = sldVar.b;
                if (qraVar != null) {
                    aw6Var2 = (aw6) ((ArrayList) qraVar.c).get(0);
                } else {
                    aw6Var2 = null;
                }
                if (aw6Var2 == null) {
                    return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
                }
                try {
                    a = aw6Var2.a();
                } catch (IOException e) {
                    tk4.g(e, true);
                    return new WebResourceResponse("text/plain", "utf-8", 503, "Server error", null, null);
                }
            } else {
                this.b = true;
                a = this.c;
            }
        } else {
            qra qraVar2 = sldVar.b;
            if (qraVar2 != null) {
                aw6Var = (aw6) ((HashMap) qraVar2.d).get(str);
            } else {
                aw6Var = null;
            }
            if (aw6Var == null) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            bw6 bw6Var = (bw6) aw6Var.a.get("content-type");
            if (bw6Var == null) {
                str2 = null;
            } else {
                str2 = bw6Var.a;
            }
            if (!"text/html".equalsIgnoreCase(str2) && !"text/css".equalsIgnoreCase(str2)) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            try {
                a = aw6Var.a();
                str3 = str2;
            } catch (IOException e2) {
                tk4.g(e2, true);
                return new WebResourceResponse("text/plain", "utf-8", 503, "Server error", null, null);
            }
        }
        return new WebResourceResponse(str3, null, a);
    }
}
