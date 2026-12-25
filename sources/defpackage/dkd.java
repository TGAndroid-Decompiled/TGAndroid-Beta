package defpackage;

import android.webkit.ValueCallback;
import android.webkit.WebView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.web.a;
public final class dkd implements ValueCallback {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public dkd(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
                jkd jkdVar = (jkd) this.b;
                gy0 gy0Var = (gy0) this.c;
                File file = (File) this.d;
                String str = (String) obj;
                gy0Var.saveWebArchive(file.getAbsolutePath(), false, new dkd(jkdVar, gy0Var, file, (a) this.e, (byte) 1));
                return;
            case 1:
                jkd jkdVar2 = (jkd) this.b;
                File file2 = (File) this.d;
                a aVar = (a) this.e;
                String str2 = (String) obj;
                ((gy0) this.c).evaluateJavascript(cn.z2(null, 2131624130).replace("$OPEN$", "false"), new Object());
                try {
                    qqa qqaVar = new qqa(file2);
                    jkdVar2.b = qqaVar;
                    if (!((ArrayList) qqaVar.c).isEmpty()) {
                        aVar.a(((xv6) ((ArrayList) jkdVar2.b.c).get(0)).a());
                        return;
                    }
                } catch (Exception e) {
                    rk4.g(e, true);
                }
                aVar.a(null);
                return;
            default:
                kld kldVar = (kld) this.b;
                WebView webView = (WebView) this.d;
                c86 c86Var = (c86) this.e;
                String str3 = (String) obj;
                cn.r((l1d) this.c);
                synchronized (kldVar.a) {
                    if (!kldVar.u && kldVar.o == webView && kldVar.p == c86Var && !kldVar.r) {
                        if (!"true".equals(str3)) {
                            rk4.d("WEB proxy: Base64 bridge installation failed; transport stopped");
                            kldVar.q();
                            return;
                        } else if (!kldVar.j(webView)) {
                            kldVar.h();
                            return;
                        } else {
                            kldVar.s = false;
                            kldVar.r = true;
                            rk4.b("WEB proxy: Base64 bridge ready");
                            kldVar.n(16, 0, new byte[]{1});
                            return;
                        }
                    }
                    return;
                }
        }
    }
}
