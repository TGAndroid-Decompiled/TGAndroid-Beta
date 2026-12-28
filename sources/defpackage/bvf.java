package defpackage;

import android.webkit.ValueCallback;
import android.webkit.WebView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.web.a;
public final class bvf implements ValueCallback {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public bvf(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
                jvf jvfVar = (jvf) this.b;
                cx0 cx0Var = (cx0) this.c;
                File file = (File) this.d;
                String str = (String) obj;
                cx0Var.saveWebArchive(file.getAbsolutePath(), false, new bvf(jvfVar, cx0Var, file, (a) this.e, (byte) 1));
                return;
            case 1:
                jvf jvfVar2 = (jvf) this.b;
                File file2 = (File) this.d;
                a aVar = (a) this.e;
                String str2 = (String) obj;
                ((cx0) this.c).evaluateJavascript(nm.z2(null, 2131624130).replace("$OPEN$", "false"), new Object());
                try {
                    fha fhaVar = new fha(file2);
                    jvfVar2.b = fhaVar;
                    if (!((ArrayList) fhaVar.c).isEmpty()) {
                        aVar.a(((lp6) ((ArrayList) jvfVar2.b.c).get(0)).a());
                        return;
                    }
                } catch (Exception e) {
                    tg4.g(e, true);
                }
                aVar.a(null);
                return;
            default:
                iwf iwfVar = (iwf) this.b;
                WebView webView = (WebView) this.d;
                f26 f26Var = (f26) this.e;
                String str3 = (String) obj;
                nm.r((ocf) this.c);
                synchronized (iwfVar.a) {
                    if (!iwfVar.u && iwfVar.o == webView && iwfVar.p == f26Var && !iwfVar.r) {
                        if (!"true".equals(str3)) {
                            tg4.d("WEB proxy: Base64 bridge installation failed; transport stopped");
                            iwfVar.q();
                            return;
                        } else if (!iwfVar.j(webView)) {
                            iwfVar.h();
                            return;
                        } else {
                            iwfVar.s = false;
                            iwfVar.r = true;
                            tg4.b("WEB proxy: Base64 bridge ready");
                            iwfVar.n(16, 0, new byte[]{1});
                            return;
                        }
                    }
                    return;
                }
        }
    }
}
