package defpackage;

import android.webkit.ValueCallback;
import android.webkit.WebView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.web.a;
public final class i6d implements ValueCallback {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public i6d(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
                p6d p6dVar = (p6d) this.b;
                uw0 uw0Var = (uw0) this.c;
                File file = (File) this.d;
                String str = (String) obj;
                uw0Var.saveWebArchive(file.getAbsolutePath(), false, new i6d(p6dVar, uw0Var, file, (a) this.e, (byte) 1));
                return;
            case 1:
                p6d p6dVar2 = (p6d) this.b;
                File file2 = (File) this.d;
                a aVar = (a) this.e;
                String str2 = (String) obj;
                ((uw0) this.c).evaluateJavascript(am.y2(null, 2131624113).replace("$OPEN$", "false"), new Object());
                try {
                    mga mgaVar = new mga(file2);
                    p6dVar2.b = mgaVar;
                    if (!((ArrayList) mgaVar.c).isEmpty()) {
                        aVar.a(((jo6) ((ArrayList) p6dVar2.b.c).get(0)).a());
                        return;
                    }
                } catch (Exception e) {
                    lf4.g(e, true);
                }
                aVar.a(null);
                return;
            default:
                o7d o7dVar = (o7d) this.b;
                WebView webView = (WebView) this.d;
                r06 r06Var = (r06) this.e;
                String str3 = (String) obj;
                am.r((nyc) this.c);
                synchronized (o7dVar.a) {
                    if (!o7dVar.u && o7dVar.o == webView && o7dVar.p == r06Var && !o7dVar.r) {
                        if (!"true".equals(str3)) {
                            lf4.d("WEB proxy: Base64 bridge installation failed; transport stopped");
                            o7dVar.q();
                            return;
                        } else if (!o7dVar.j(webView)) {
                            o7dVar.h();
                            return;
                        } else {
                            o7dVar.s = false;
                            o7dVar.r = true;
                            lf4.b("WEB proxy: Base64 bridge ready");
                            o7dVar.n(16, 0, new byte[]{1});
                            return;
                        }
                    }
                    return;
                }
        }
    }
}
