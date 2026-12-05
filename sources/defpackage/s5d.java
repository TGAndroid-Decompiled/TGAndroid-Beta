package defpackage;

import android.webkit.ValueCallback;
import android.webkit.WebView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.web.a;
public final class s5d implements ValueCallback {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public s5d(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
                y5d y5dVar = (y5d) this.b;
                lw0 lw0Var = (lw0) this.c;
                File file = (File) this.d;
                String str = (String) obj;
                lw0Var.saveWebArchive(file.getAbsolutePath(), false, new s5d(y5dVar, lw0Var, file, (a) this.e, (byte) 1));
                return;
            case 1:
                y5d y5dVar2 = (y5d) this.b;
                File file2 = (File) this.d;
                a aVar = (a) this.e;
                String str2 = (String) obj;
                ((lw0) this.c).evaluateJavascript(pl.x2(null, 2131624112).replace("$OPEN$", "false"), new Object());
                try {
                    s6d s6dVar = new s6d(file2);
                    y5dVar2.b = s6dVar;
                    if (!((ArrayList) s6dVar.c).isEmpty()) {
                        aVar.a(((zm6) ((ArrayList) y5dVar2.b.c).get(0)).a());
                        return;
                    }
                } catch (Exception e) {
                    ef4.g(e, true);
                }
                aVar.a(null);
                return;
            default:
                w6d w6dVar = (w6d) this.b;
                WebView webView = (WebView) this.d;
                kz5 kz5Var = (kz5) this.e;
                String str3 = (String) obj;
                pl.r((tyc) this.c);
                synchronized (w6dVar.a) {
                    if (!w6dVar.u && w6dVar.o == webView && w6dVar.p == kz5Var && !w6dVar.r) {
                        if (!"true".equals(str3)) {
                            ef4.d("WEB proxy: Base64 bridge installation failed; transport stopped");
                            w6dVar.q();
                            return;
                        } else if (!w6dVar.j(webView)) {
                            w6dVar.h();
                            return;
                        } else {
                            w6dVar.s = false;
                            w6dVar.r = true;
                            ef4.b("WEB proxy: Base64 bridge ready");
                            w6dVar.n(16, 0, new byte[]{1});
                            return;
                        }
                    }
                    return;
                }
        }
    }
}
