package defpackage;

import android.webkit.ValueCallback;
import android.webkit.WebView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.web.a;
public final class t4f implements ValueCallback {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public t4f(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
                z4f z4fVar = (z4f) this.b;
                cy0 cy0Var = (cy0) this.c;
                File file = (File) this.d;
                String str = (String) obj;
                cy0Var.saveWebArchive(file.getAbsolutePath(), false, new t4f(z4fVar, cy0Var, file, (a) this.e, (byte) 1));
                return;
            case 1:
                z4f z4fVar2 = (z4f) this.b;
                File file2 = (File) this.d;
                a aVar = (a) this.e;
                String str2 = (String) obj;
                ((cy0) this.c).evaluateJavascript(an.z2(null, 2131624130).replace("$OPEN$", "false"), new Object());
                try {
                    t5f t5fVar = new t5f(file2);
                    z4fVar2.b = t5fVar;
                    if (!((ArrayList) t5fVar.c).isEmpty()) {
                        aVar.a(((tv6) ((ArrayList) z4fVar2.b.c).get(0)).a());
                        return;
                    }
                } catch (Exception e) {
                    mk4.g(e, true);
                }
                aVar.a(null);
                return;
            default:
                x5f x5fVar = (x5f) this.b;
                WebView webView = (WebView) this.d;
                x76 x76Var = (x76) this.e;
                String str3 = (String) obj;
                an.r((yle) this.c);
                synchronized (x5fVar.a) {
                    if (!x5fVar.u && x5fVar.o == webView && x5fVar.p == x76Var && !x5fVar.r) {
                        if (!"true".equals(str3)) {
                            mk4.d("WEB proxy: Base64 bridge installation failed; transport stopped");
                            x5fVar.q();
                            return;
                        } else if (!x5fVar.j(webView)) {
                            x5fVar.h();
                            return;
                        } else {
                            x5fVar.s = false;
                            x5fVar.r = true;
                            mk4.b("WEB proxy: Base64 bridge ready");
                            x5fVar.n(16, 0, new byte[]{1});
                            return;
                        }
                    }
                    return;
                }
        }
    }
}
