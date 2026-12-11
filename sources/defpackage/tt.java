package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import org.telegram.ui.m;
import org.telegram.ui.o;
public final class tt implements xkc {
    public final byte a;
    public final o b;

    public tt(o oVar, byte b) {
        this.a = b;
        this.b = oVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        o oVar = this.b;
        switch (b) {
            case 0:
                b6 b6Var = oVar.r0;
                float f = -((Integer) obj).intValue();
                oVar.q0 = f;
                b6Var.setTranslationY(((1.0f - oVar.a1) * am.M(51.0f)) + f);
                return;
            case 1:
                String str = (String) obj;
                if (!TextUtils.isEmpty(str)) {
                    oVar.i0.c0.setText(str);
                    gu0 gu0Var = oVar.i0.c0;
                    gu0Var.setSelection(gu0Var.getText().length());
                    am.H3(oVar.i0.c0);
                    return;
                }
                return;
            case 2:
                String str2 = (String) obj;
                if (oVar.M != null && str2 != null) {
                    oVar.i0.k(false);
                    if (v11.g(Uri.parse(str2), false, null)) {
                        ox oxVar = oVar.L;
                        if (oxVar != null) {
                            oxVar.a(true);
                        }
                        v11.m(oVar.M, str2, false, false, null);
                        return;
                    } else if (!v11.n(oVar.M, str2, false)) {
                        m mVar = oVar.v0[0];
                        if (mVar != null && mVar.getWebView() != null) {
                            oVar.v0[0].getWebView().loadUrl(str2);
                            return;
                        } else {
                            v11.p(str2);
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
            default:
                w11 w11Var = (w11) obj;
                if (oVar.M != null && w11Var != null) {
                    oVar.i0.k(false);
                    m mVar2 = oVar.v0[0];
                    if (mVar2 != null && mVar2.getWebView() != null) {
                        oVar.v0[0].getWebView().d(w11Var.c, w11Var.d);
                        return;
                    } else {
                        v11.p(w11Var.c);
                        return;
                    }
                }
                return;
        }
    }
}
