package defpackage;

import android.webkit.ValueCallback;
import android.webkit.WebView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.web.a;
public final class e8d implements ValueCallback {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public e8d(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
                l8d l8dVar = (l8d) this.b;
                uw0 uw0Var = (uw0) this.c;
                File file = (File) this.d;
                String str = (String) obj;
                uw0Var.saveWebArchive(file.getAbsolutePath(), false, new e8d(l8dVar, uw0Var, file, (a) this.e, (byte) 1));
                return;
            case 1:
                l8d l8dVar2 = (l8d) this.b;
                File file2 = (File) this.d;
                a aVar = (a) this.e;
                String str2 = (String) obj;
                ((uw0) this.c).evaluateJavascript(bm.y2(null, 2131624113).replace("$OPEN$", "false"), new Object());
                try {
                    wha whaVar = new wha(file2);
                    l8dVar2.b = whaVar;
                    if (!((ArrayList) whaVar.c).isEmpty()) {
                        aVar.a(((fp6) ((ArrayList) l8dVar2.b.c).get(0)).a());
                        return;
                    }
                } catch (Exception e) {
                    zf4.g(e, true);
                }
                aVar.a(null);
                return;
            default:
                j9d j9dVar = (j9d) this.b;
                WebView webView = (WebView) this.d;
                n16 n16Var = (n16) this.e;
                String str3 = (String) obj;
                bm.r((szc) this.c);
                synchronized (j9dVar.a) {
                    if (!j9dVar.u && j9dVar.o == webView && j9dVar.p == n16Var && !j9dVar.r) {
                        if (!"true".equals(str3)) {
                            zf4.d("WEB proxy: Base64 bridge installation failed; transport stopped");
                            j9dVar.q();
                            return;
                        } else if (!j9dVar.j(webView)) {
                            j9dVar.h();
                            return;
                        } else {
                            j9dVar.s = false;
                            j9dVar.r = true;
                            zf4.b("WEB proxy: Base64 bridge ready");
                            j9dVar.n(16, 0, new byte[]{1});
                            return;
                        }
                    }
                    return;
                }
        }
    }
}
