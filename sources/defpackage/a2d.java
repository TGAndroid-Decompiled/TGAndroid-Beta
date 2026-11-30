package defpackage;

import android.webkit.ValueCallback;
import android.webkit.WebView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.web.a;
public final class a2d implements ValueCallback {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public a2d(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
                g2d g2dVar = (g2d) this.b;
                nv0 nv0Var = (nv0) this.c;
                File file = (File) this.d;
                String str = (String) obj;
                nv0Var.saveWebArchive(file.getAbsolutePath(), false, new a2d(g2dVar, nv0Var, file, (a) this.e, (byte) 1));
                return;
            case 1:
                g2d g2dVar2 = (g2d) this.b;
                File file2 = (File) this.d;
                a aVar = (a) this.e;
                String str2 = (String) obj;
                ((nv0) this.c).evaluateJavascript(hl.w2(null, 2131624112).replace("$OPEN$", "false"), new Object());
                try {
                    a3d a3dVar = new a3d(file2);
                    g2dVar2.b = a3dVar;
                    if (!((ArrayList) a3dVar.c).isEmpty()) {
                        aVar.a(((wk6) ((ArrayList) g2dVar2.b.c).get(0)).a());
                        return;
                    }
                } catch (Exception e) {
                    ed4.g(e, true);
                }
                aVar.a(null);
                return;
            default:
                e3d e3dVar = (e3d) this.b;
                WebView webView = (WebView) this.d;
                gx5 gx5Var = (gx5) this.e;
                String str3 = (String) obj;
                hl.r((kwc) this.c);
                synchronized (e3dVar.a) {
                    if (!e3dVar.u && e3dVar.o == webView && e3dVar.p == gx5Var && !e3dVar.r) {
                        if (!"true".equals(str3)) {
                            ed4.d("WEB proxy: Base64 bridge installation failed; transport stopped");
                            e3dVar.q();
                            return;
                        } else if (!e3dVar.j(webView)) {
                            e3dVar.h();
                            return;
                        } else {
                            e3dVar.s = false;
                            e3dVar.r = true;
                            ed4.b("WEB proxy: Base64 bridge ready");
                            e3dVar.n(16, 0, new byte[]{1});
                            return;
                        }
                    }
                    return;
                }
        }
    }
}
