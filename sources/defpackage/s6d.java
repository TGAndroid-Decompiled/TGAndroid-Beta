package defpackage;

import android.webkit.ValueCallback;
import android.webkit.WebView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.web.a;
public final class s6d implements ValueCallback {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public s6d(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
                z6d z6dVar = (z6d) this.b;
                vw0 vw0Var = (vw0) this.c;
                File file = (File) this.d;
                String str = (String) obj;
                vw0Var.saveWebArchive(file.getAbsolutePath(), false, new s6d(z6dVar, vw0Var, file, (a) this.e, (byte) 1));
                return;
            case 1:
                z6d z6dVar2 = (z6d) this.b;
                File file2 = (File) this.d;
                a aVar = (a) this.e;
                String str2 = (String) obj;
                ((vw0) this.c).evaluateJavascript(bm.y2(null, 2131624113).replace("$OPEN$", "false"), new Object());
                try {
                    uga ugaVar = new uga(file2);
                    z6dVar2.b = ugaVar;
                    if (!((ArrayList) ugaVar.c).isEmpty()) {
                        aVar.a(((ko6) ((ArrayList) z6dVar2.b.c).get(0)).a());
                        return;
                    }
                } catch (Exception e) {
                    mf4.g(e, true);
                }
                aVar.a(null);
                return;
            default:
                x7d x7dVar = (x7d) this.b;
                WebView webView = (WebView) this.d;
                t06 t06Var = (t06) this.e;
                String str3 = (String) obj;
                bm.r((szc) this.c);
                synchronized (x7dVar.a) {
                    if (!x7dVar.u && x7dVar.o == webView && x7dVar.p == t06Var && !x7dVar.r) {
                        if (!"true".equals(str3)) {
                            mf4.d("WEB proxy: Base64 bridge installation failed; transport stopped");
                            x7dVar.q();
                            return;
                        } else if (!x7dVar.j(webView)) {
                            x7dVar.h();
                            return;
                        } else {
                            x7dVar.s = false;
                            x7dVar.r = true;
                            mf4.b("WEB proxy: Base64 bridge ready");
                            x7dVar.n(16, 0, new byte[]{1});
                            return;
                        }
                    }
                    return;
                }
        }
    }
}
