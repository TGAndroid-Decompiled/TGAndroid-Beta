package defpackage;

import android.webkit.ValueCallback;
import android.webkit.WebView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.web.a;
public final class d3d implements ValueCallback {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public d3d(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
                j3d j3dVar = (j3d) this.b;
                yv0 yv0Var = (yv0) this.c;
                File file = (File) this.d;
                String str = (String) obj;
                yv0Var.saveWebArchive(file.getAbsolutePath(), false, new d3d(j3dVar, yv0Var, file, (a) this.e, (byte) 1));
                return;
            case 1:
                j3d j3dVar2 = (j3d) this.b;
                File file2 = (File) this.d;
                a aVar = (a) this.e;
                String str2 = (String) obj;
                ((yv0) this.c).evaluateJavascript(gl.w2(null, 2131624112).replace("$OPEN$", "false"), new Object());
                try {
                    d4d d4dVar = new d4d(file2);
                    j3dVar2.b = d4dVar;
                    if (!((ArrayList) d4dVar.c).isEmpty()) {
                        aVar.a(((ul6) ((ArrayList) j3dVar2.b.c).get(0)).a());
                        return;
                    }
                } catch (Exception e) {
                    ae4.g(e, true);
                }
                aVar.a(null);
                return;
            default:
                h4d h4dVar = (h4d) this.b;
                WebView webView = (WebView) this.d;
                fy5 fy5Var = (fy5) this.e;
                String str3 = (String) obj;
                gl.r((pxc) this.c);
                synchronized (h4dVar.a) {
                    if (!h4dVar.u && h4dVar.o == webView && h4dVar.p == fy5Var && !h4dVar.r) {
                        if (!"true".equals(str3)) {
                            ae4.d("WEB proxy: Base64 bridge installation failed; transport stopped");
                            h4dVar.q();
                            return;
                        } else if (!h4dVar.j(webView)) {
                            h4dVar.h();
                            return;
                        } else {
                            h4dVar.s = false;
                            h4dVar.r = true;
                            ae4.b("WEB proxy: Base64 bridge ready");
                            h4dVar.n(16, 0, new byte[]{1});
                            return;
                        }
                    }
                    return;
                }
        }
    }
}
