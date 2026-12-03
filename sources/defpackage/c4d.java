package defpackage;

import android.webkit.ValueCallback;
import android.webkit.WebView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.web.a;
public final class c4d implements ValueCallback {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public c4d(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    @Override
    public final void onReceiveValue(Object obj) {
        switch (this.a) {
            case 0:
                i4d i4dVar = (i4d) this.b;
                kw0 kw0Var = (kw0) this.c;
                File file = (File) this.d;
                String str = (String) obj;
                kw0Var.saveWebArchive(file.getAbsolutePath(), false, new c4d(i4dVar, kw0Var, file, (a) this.e, (byte) 1));
                return;
            case 1:
                i4d i4dVar2 = (i4d) this.b;
                File file2 = (File) this.d;
                a aVar = (a) this.e;
                String str2 = (String) obj;
                ((kw0) this.c).evaluateJavascript(ol.w2(null, 2131624112).replace("$OPEN$", "false"), new Object());
                try {
                    c5d c5dVar = new c5d(file2);
                    i4dVar2.b = c5dVar;
                    if (!((ArrayList) c5dVar.c).isEmpty()) {
                        aVar.a(((nm6) ((ArrayList) i4dVar2.b.c).get(0)).a());
                        return;
                    }
                } catch (Exception e) {
                    ue4.g(e, true);
                }
                aVar.a(null);
                return;
            default:
                g5d g5dVar = (g5d) this.b;
                WebView webView = (WebView) this.d;
                yy5 yy5Var = (yy5) this.e;
                String str3 = (String) obj;
                ol.r((kyc) this.c);
                synchronized (g5dVar.a) {
                    if (!g5dVar.u && g5dVar.o == webView && g5dVar.p == yy5Var && !g5dVar.r) {
                        if (!"true".equals(str3)) {
                            ue4.d("WEB proxy: Base64 bridge installation failed; transport stopped");
                            g5dVar.q();
                            return;
                        } else if (!g5dVar.j(webView)) {
                            g5dVar.h();
                            return;
                        } else {
                            g5dVar.s = false;
                            g5dVar.r = true;
                            ue4.b("WEB proxy: Base64 bridge ready");
                            g5dVar.n(16, 0, new byte[]{1});
                            return;
                        }
                    }
                    return;
                }
        }
    }
}
