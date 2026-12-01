package defpackage;

import android.webkit.ValueCallback;
import android.webkit.WebView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.web.a;
public final class e3d implements ValueCallback {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public e3d(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
                k3d k3dVar = (k3d) this.b;
                yv0 yv0Var = (yv0) this.c;
                File file = (File) this.d;
                String str = (String) obj;
                yv0Var.saveWebArchive(file.getAbsolutePath(), false, new e3d(k3dVar, yv0Var, file, (a) this.e, (byte) 1));
                return;
            case 1:
                k3d k3dVar2 = (k3d) this.b;
                File file2 = (File) this.d;
                a aVar = (a) this.e;
                String str2 = (String) obj;
                ((yv0) this.c).evaluateJavascript(gl.w2(null, 2131624112).replace("$OPEN$", "false"), new Object());
                try {
                    e4d e4dVar = new e4d(file2);
                    k3dVar2.b = e4dVar;
                    if (!((ArrayList) e4dVar.c).isEmpty()) {
                        aVar.a(((tl6) ((ArrayList) k3dVar2.b.c).get(0)).a());
                        return;
                    }
                } catch (Exception e) {
                    zd4.g(e, true);
                }
                aVar.a(null);
                return;
            default:
                j4d j4dVar = (j4d) this.b;
                WebView webView = (WebView) this.d;
                ey5 ey5Var = (ey5) this.e;
                String str3 = (String) obj;
                gl.r((pxc) this.c);
                synchronized (j4dVar.a) {
                    if (!j4dVar.u && j4dVar.o == webView && j4dVar.p == ey5Var && !j4dVar.r) {
                        if (!"true".equals(str3)) {
                            zd4.d("WEB proxy: Base64 bridge installation failed; transport stopped");
                            j4dVar.q();
                            return;
                        } else if (!j4dVar.j(webView)) {
                            j4dVar.h();
                            return;
                        } else {
                            j4dVar.s = false;
                            j4dVar.r = true;
                            zd4.b("WEB proxy: Base64 bridge ready");
                            j4dVar.n(16, 0, new byte[]{1});
                            return;
                        }
                    }
                    return;
                }
        }
    }
}
