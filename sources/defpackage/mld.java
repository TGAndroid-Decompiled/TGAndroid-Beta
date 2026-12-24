package defpackage;

import android.webkit.ValueCallback;
import android.webkit.WebView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.web.a;
public final class mld implements ValueCallback {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public mld(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
                sld sldVar = (sld) this.b;
                hy0 hy0Var = (hy0) this.c;
                File file = (File) this.d;
                String str = (String) obj;
                hy0Var.saveWebArchive(file.getAbsolutePath(), false, new mld(sldVar, hy0Var, file, (a) this.e, (byte) 1));
                return;
            case 1:
                sld sldVar2 = (sld) this.b;
                File file2 = (File) this.d;
                a aVar = (a) this.e;
                String str2 = (String) obj;
                ((hy0) this.c).evaluateJavascript(cn.z2(null, 2131624130).replace("$OPEN$", "false"), new Object());
                try {
                    qra qraVar = new qra(file2);
                    sldVar2.b = qraVar;
                    if (!((ArrayList) qraVar.c).isEmpty()) {
                        aVar.a(((aw6) ((ArrayList) sldVar2.b.c).get(0)).a());
                        return;
                    }
                } catch (Exception e) {
                    tk4.g(e, true);
                }
                aVar.a(null);
                return;
            default:
                smd smdVar = (smd) this.b;
                WebView webView = (WebView) this.d;
                f86 f86Var = (f86) this.e;
                String str3 = (String) obj;
                cn.r((d0d) this.c);
                synchronized (smdVar.a) {
                    if (!smdVar.u && smdVar.o == webView && smdVar.p == f86Var && !smdVar.r) {
                        if (!"true".equals(str3)) {
                            tk4.d("WEB proxy: Base64 bridge installation failed; transport stopped");
                            smdVar.q();
                            return;
                        } else if (!smdVar.j(webView)) {
                            smdVar.h();
                            return;
                        } else {
                            smdVar.s = false;
                            smdVar.r = true;
                            tk4.b("WEB proxy: Base64 bridge ready");
                            smdVar.n(16, 0, new byte[]{1});
                            return;
                        }
                    }
                    return;
                }
        }
    }
}
