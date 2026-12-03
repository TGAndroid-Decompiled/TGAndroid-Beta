package defpackage;

import android.webkit.ValueCallback;
import android.webkit.WebView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.web.a;
public final class d4d implements ValueCallback {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public d4d(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
                j4d j4dVar = (j4d) this.b;
                lw0 lw0Var = (lw0) this.c;
                File file = (File) this.d;
                String str = (String) obj;
                lw0Var.saveWebArchive(file.getAbsolutePath(), false, new d4d(j4dVar, lw0Var, file, (a) this.e, (byte) 1));
                return;
            case 1:
                j4d j4dVar2 = (j4d) this.b;
                File file2 = (File) this.d;
                a aVar = (a) this.e;
                String str2 = (String) obj;
                ((lw0) this.c).evaluateJavascript(pl.x2(null, 2131624112).replace("$OPEN$", "false"), new Object());
                try {
                    d5d d5dVar = new d5d(file2);
                    j4dVar2.b = d5dVar;
                    if (!((ArrayList) d5dVar.c).isEmpty()) {
                        aVar.a(((pm6) ((ArrayList) j4dVar2.b.c).get(0)).a());
                        return;
                    }
                } catch (Exception e) {
                    ve4.g(e, true);
                }
                aVar.a(null);
                return;
            default:
                h5d h5dVar = (h5d) this.b;
                WebView webView = (WebView) this.d;
                az5 az5Var = (az5) this.e;
                String str3 = (String) obj;
                pl.r((lyc) this.c);
                synchronized (h5dVar.a) {
                    if (!h5dVar.u && h5dVar.o == webView && h5dVar.p == az5Var && !h5dVar.r) {
                        if (!"true".equals(str3)) {
                            ve4.d("WEB proxy: Base64 bridge installation failed; transport stopped");
                            h5dVar.q();
                            return;
                        } else if (!h5dVar.j(webView)) {
                            h5dVar.h();
                            return;
                        } else {
                            h5dVar.s = false;
                            h5dVar.r = true;
                            ve4.b("WEB proxy: Base64 bridge ready");
                            h5dVar.n(16, 0, new byte[]{1});
                            return;
                        }
                    }
                    return;
                }
        }
    }
}
