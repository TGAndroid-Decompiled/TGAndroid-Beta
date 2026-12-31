package defpackage;

import android.webkit.ValueCallback;
import android.webkit.WebView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.web.a;
public final class q6g implements ValueCallback {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public q6g(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
                x6g x6gVar = (x6g) this.b;
                sw0 sw0Var = (sw0) this.c;
                File file = (File) this.d;
                String str = (String) obj;
                sw0Var.saveWebArchive(file.getAbsolutePath(), false, new q6g(x6gVar, sw0Var, file, (a) this.e, (byte) 1));
                return;
            case 1:
                x6g x6gVar2 = (x6g) this.b;
                File file2 = (File) this.d;
                a aVar = (a) this.e;
                String str2 = (String) obj;
                ((sw0) this.c).evaluateJavascript(pm.z2(null, 2131624130).replace("$OPEN$", "false"), new Object());
                try {
                    sca scaVar = new sca(file2);
                    x6gVar2.b = scaVar;
                    if (!((ArrayList) scaVar.c).isEmpty()) {
                        aVar.a(((pm6) ((ArrayList) x6gVar2.b.c).get(0)).a());
                        return;
                    }
                } catch (Exception e) {
                    qe4.g(e, true);
                }
                aVar.a(null);
                return;
            default:
                v7g v7gVar = (v7g) this.b;
                WebView webView = (WebView) this.d;
                vy5 vy5Var = (vy5) this.e;
                String str3 = (String) obj;
                pm.r((gmf) this.c);
                synchronized (v7gVar.a) {
                    if (!v7gVar.u && v7gVar.o == webView && v7gVar.p == vy5Var && !v7gVar.r) {
                        if (!"true".equals(str3)) {
                            qe4.d("WEB proxy: Base64 bridge installation failed; transport stopped");
                            v7gVar.q();
                            return;
                        } else if (!v7gVar.j(webView)) {
                            v7gVar.h();
                            return;
                        } else {
                            v7gVar.s = false;
                            v7gVar.r = true;
                            qe4.b("WEB proxy: Base64 bridge ready");
                            v7gVar.n(16, 0, new byte[]{1});
                            return;
                        }
                    }
                    return;
                }
        }
    }
}
