package defpackage;

import android.webkit.ValueCallback;
import android.webkit.WebView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.web.a;
public final class a3d implements ValueCallback {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public a3d(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
                g3d g3dVar = (g3d) this.b;
                yv0 yv0Var = (yv0) this.c;
                File file = (File) this.d;
                String str = (String) obj;
                yv0Var.saveWebArchive(file.getAbsolutePath(), false, new a3d(g3dVar, yv0Var, file, (a) this.e, (byte) 1));
                return;
            case 1:
                g3d g3dVar2 = (g3d) this.b;
                File file2 = (File) this.d;
                a aVar = (a) this.e;
                String str2 = (String) obj;
                ((yv0) this.c).evaluateJavascript(gl.w2(null, 2131624112).replace("$OPEN$", "false"), new Object());
                try {
                    a4d a4dVar = new a4d(file2);
                    g3dVar2.b = a4dVar;
                    if (!((ArrayList) a4dVar.c).isEmpty()) {
                        aVar.a(((tl6) ((ArrayList) g3dVar2.b.c).get(0)).a());
                        return;
                    }
                } catch (Exception e) {
                    zd4.g(e, true);
                }
                aVar.a(null);
                return;
            default:
                e4d e4dVar = (e4d) this.b;
                WebView webView = (WebView) this.d;
                ey5 ey5Var = (ey5) this.e;
                String str3 = (String) obj;
                gl.r((mxc) this.c);
                synchronized (e4dVar.a) {
                    if (!e4dVar.u && e4dVar.o == webView && e4dVar.p == ey5Var && !e4dVar.r) {
                        if (!"true".equals(str3)) {
                            zd4.d("WEB proxy: Base64 bridge installation failed; transport stopped");
                            e4dVar.q();
                            return;
                        } else if (!e4dVar.j(webView)) {
                            e4dVar.h();
                            return;
                        } else {
                            e4dVar.s = false;
                            e4dVar.r = true;
                            zd4.b("WEB proxy: Base64 bridge ready");
                            e4dVar.n(16, 0, new byte[]{1});
                            return;
                        }
                    }
                    return;
                }
        }
    }
}
