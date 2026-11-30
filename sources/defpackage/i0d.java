package defpackage;

import android.webkit.ValueCallback;
import android.webkit.WebView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.web.a;
public final class i0d implements ValueCallback {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public i0d(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
                o0d o0dVar = (o0d) this.b;
                nv0 nv0Var = (nv0) this.c;
                File file = (File) this.d;
                String str = (String) obj;
                nv0Var.saveWebArchive(file.getAbsolutePath(), false, new i0d(o0dVar, nv0Var, file, (a) this.e, (byte) 1));
                return;
            case 1:
                o0d o0dVar2 = (o0d) this.b;
                File file2 = (File) this.d;
                a aVar = (a) this.e;
                String str2 = (String) obj;
                ((nv0) this.c).evaluateJavascript(gl.w2(null, 2131624112).replace("$OPEN$", "false"), new Object());
                try {
                    i1d i1dVar = new i1d(file2);
                    o0dVar2.b = i1dVar;
                    if (!((ArrayList) i1dVar.c).isEmpty()) {
                        aVar.a(((sj6) ((ArrayList) o0dVar2.b.c).get(0)).a());
                        return;
                    }
                } catch (Exception e) {
                    yc4.g(e, true);
                }
                aVar.a(null);
                return;
            default:
                m1d m1dVar = (m1d) this.b;
                WebView webView = (WebView) this.d;
                dw5 dw5Var = (dw5) this.e;
                String str3 = (String) obj;
                gl.r((avc) this.c);
                synchronized (m1dVar.a) {
                    if (!m1dVar.u && m1dVar.o == webView && m1dVar.p == dw5Var && !m1dVar.r) {
                        if (!"true".equals(str3)) {
                            yc4.d("WEB proxy: Base64 bridge installation failed; transport stopped");
                            m1dVar.q();
                            return;
                        } else if (!m1dVar.j(webView)) {
                            m1dVar.h();
                            return;
                        } else {
                            m1dVar.s = false;
                            m1dVar.r = true;
                            yc4.b("WEB proxy: Base64 bridge ready");
                            m1dVar.n(16, 0, new byte[]{1});
                            return;
                        }
                    }
                    return;
                }
        }
    }
}
