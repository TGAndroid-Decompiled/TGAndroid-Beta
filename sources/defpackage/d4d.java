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
public final class d4d extends WebViewClient {
    public boolean a = true;
    public boolean b;
    public final InputStream c;
    public final i4d d;

    public d4d(i4d i4dVar, InputStream inputStream) {
        this.d = i4dVar;
        this.c = inputStream;
    }

    @Override
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        nm6 nm6Var;
        String str2;
        InputStream a;
        String str3;
        nm6 nm6Var2;
        if (this.a) {
            this.a = false;
            String w2 = ol.w2(null, 2131624069);
            boolean z = d21.a;
            return new WebResourceResponse("text/html", "UTF-8", new ByteArrayInputStream(ig4.y("<script>\n", w2.replace("$DEBUG$", "true"), "\n</script>").getBytes(StandardCharsets.UTF_8)));
        }
        i4d i4dVar = this.d;
        if (str != null && str.endsWith("/index.html")) {
            str3 = "application/octet-stream";
            if (this.b) {
                c5d c5dVar = i4dVar.b;
                if (c5dVar != null) {
                    nm6Var2 = (nm6) ((ArrayList) c5dVar.c).get(0);
                } else {
                    nm6Var2 = null;
                }
                if (nm6Var2 == null) {
                    return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
                }
                try {
                    a = nm6Var2.a();
                } catch (IOException e) {
                    ue4.g(e, true);
                    return new WebResourceResponse("text/plain", "utf-8", 503, "Server error", null, null);
                }
            } else {
                this.b = true;
                a = this.c;
            }
        } else {
            c5d c5dVar2 = i4dVar.b;
            if (c5dVar2 != null) {
                nm6Var = (nm6) ((HashMap) c5dVar2.d).get(str);
            } else {
                nm6Var = null;
            }
            if (nm6Var == null) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            om6 om6Var = (om6) nm6Var.a.get("content-type");
            if (om6Var == null) {
                str2 = null;
            } else {
                str2 = om6Var.a;
            }
            if (!"text/html".equalsIgnoreCase(str2) && !"text/css".equalsIgnoreCase(str2)) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            try {
                a = nm6Var.a();
                str3 = str2;
            } catch (IOException e2) {
                ue4.g(e2, true);
                return new WebResourceResponse("text/plain", "utf-8", 503, "Server error", null, null);
            }
        }
        return new WebResourceResponse(str3, null, a);
    }
}
