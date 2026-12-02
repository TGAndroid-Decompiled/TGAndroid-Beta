package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import org.telegram.ui.m;
import org.telegram.ui.o;
public final class gt implements qic {
    public final byte a;
    public final o b;

    public gt(o oVar, byte b) {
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
                b6Var.setTranslationY(((1.0f - oVar.a1) * ol.M(51.0f)) + f);
                return;
            case 1:
                String str = (String) obj;
                if (!TextUtils.isEmpty(str)) {
                    oVar.i0.c0.setText(str);
                    vt0 vt0Var = oVar.i0.c0;
                    vt0Var.setSelection(vt0Var.getText().length());
                    ol.F3(oVar.i0.c0);
                    return;
                }
                return;
            case 2:
                String str2 = (String) obj;
                if (oVar.M != null && str2 != null) {
                    oVar.i0.k(false);
                    if (k11.g(Uri.parse(str2), false, null)) {
                        ex exVar = oVar.L;
                        if (exVar != null) {
                            exVar.a(true);
                        }
                        k11.m(oVar.M, str2, false, false, null);
                        return;
                    } else if (!k11.n(oVar.M, str2, false)) {
                        m mVar = oVar.v0[0];
                        if (mVar != null && mVar.getWebView() != null) {
                            oVar.v0[0].getWebView().loadUrl(str2);
                            return;
                        } else {
                            k11.p(str2);
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
            default:
                l11 l11Var = (l11) obj;
                if (oVar.M != null && l11Var != null) {
                    oVar.i0.k(false);
                    m mVar2 = oVar.v0[0];
                    if (mVar2 != null && mVar2.getWebView() != null) {
                        oVar.v0[0].getWebView().d(l11Var.c, l11Var.d);
                        return;
                    } else {
                        k11.p(l11Var.c);
                        return;
                    }
                }
                return;
        }
    }
}
