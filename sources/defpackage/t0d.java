package defpackage;

import android.webkit.ValueCallback;
import android.webkit.WebView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.web.a;
public final class t0d implements ValueCallback {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public t0d(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
                z0d z0dVar = (z0d) this.b;
                mw0 mw0Var = (mw0) this.c;
                File file = (File) this.d;
                String str = (String) obj;
                mw0Var.saveWebArchive(file.getAbsolutePath(), false, new t0d(z0dVar, mw0Var, file, (a) this.e, (byte) 1));
                return;
            case 1:
                z0d z0dVar2 = (z0d) this.b;
                File file2 = (File) this.d;
                a aVar = (a) this.e;
                String str2 = (String) obj;
                ((mw0) this.c).evaluateJavascript(hm.v2(null, 2131624110).replace("$OPEN$", "false"), new Object());
                try {
                    t1d t1dVar = new t1d(file2);
                    z0dVar2.b = t1dVar;
                    if (!((ArrayList) t1dVar.c).isEmpty()) {
                        aVar.a(((nk6) ((ArrayList) z0dVar2.b.c).get(0)).a());
                        return;
                    }
                } catch (Exception e) {
                    fd4.g(e, true);
                }
                aVar.a(null);
                return;
            default:
                x1d x1dVar = (x1d) this.b;
                WebView webView = (WebView) this.d;
                yw5 yw5Var = (yw5) this.e;
                String str3 = (String) obj;
                hm.r((pzc) this.c);
                synchronized (x1dVar.a) {
                    if (!x1dVar.u && x1dVar.o == webView && x1dVar.p == yw5Var && !x1dVar.r) {
                        if (!"true".equals(str3)) {
                            fd4.d("WEB proxy: Base64 bridge installation failed; transport stopped");
                            x1dVar.q();
                            return;
                        } else if (!x1dVar.j(webView)) {
                            x1dVar.h();
                            return;
                        } else {
                            x1dVar.s = false;
                            x1dVar.r = true;
                            fd4.b("WEB proxy: Base64 bridge ready");
                            x1dVar.n(16, 0, new byte[]{1});
                            return;
                        }
                    }
                    return;
                }
        }
    }
}
