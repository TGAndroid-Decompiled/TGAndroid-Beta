package defpackage;

import android.webkit.ValueCallback;
import android.webkit.WebView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.web.a;
public final class n8d implements ValueCallback {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public n8d(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
                u8d u8dVar = (u8d) this.b;
                uw0 uw0Var = (uw0) this.c;
                File file = (File) this.d;
                String str = (String) obj;
                uw0Var.saveWebArchive(file.getAbsolutePath(), false, new n8d(u8dVar, uw0Var, file, (a) this.e, (byte) 1));
                return;
            case 1:
                u8d u8dVar2 = (u8d) this.b;
                File file2 = (File) this.d;
                a aVar = (a) this.e;
                String str2 = (String) obj;
                ((uw0) this.c).evaluateJavascript(bm.y2(null, 2131624113).replace("$OPEN$", "false"), new Object());
                try {
                    zha zhaVar = new zha(file2);
                    u8dVar2.b = zhaVar;
                    if (!((ArrayList) zhaVar.c).isEmpty()) {
                        aVar.a(((hp6) ((ArrayList) u8dVar2.b.c).get(0)).a());
                        return;
                    }
                } catch (Exception e) {
                    bg4.g(e, true);
                }
                aVar.a(null);
                return;
            default:
                s9d s9dVar = (s9d) this.b;
                WebView webView = (WebView) this.d;
                p16 p16Var = (p16) this.e;
                String str3 = (String) obj;
                bm.r((b0d) this.c);
                synchronized (s9dVar.a) {
                    if (!s9dVar.u && s9dVar.o == webView && s9dVar.p == p16Var && !s9dVar.r) {
                        if (!"true".equals(str3)) {
                            bg4.d("WEB proxy: Base64 bridge installation failed; transport stopped");
                            s9dVar.q();
                            return;
                        } else if (!s9dVar.j(webView)) {
                            s9dVar.h();
                            return;
                        } else {
                            s9dVar.s = false;
                            s9dVar.r = true;
                            bg4.b("WEB proxy: Base64 bridge ready");
                            s9dVar.n(16, 0, new byte[]{1});
                            return;
                        }
                    }
                    return;
                }
        }
    }
}
