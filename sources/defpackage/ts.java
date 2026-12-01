package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import org.telegram.ui.m;
import org.telegram.ui.o;
public final class ts implements vhc {
    public final byte a;
    public final o b;

    public ts(o oVar, byte b) {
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
                b6Var.setTranslationY(((1.0f - oVar.a1) * gl.M(51.0f)) + f);
                return;
            case 1:
                String str = (String) obj;
                if (!TextUtils.isEmpty(str)) {
                    oVar.i0.c0.setText(str);
                    jt0 jt0Var = oVar.i0.c0;
                    jt0Var.setSelection(jt0Var.getText().length());
                    gl.F3(oVar.i0.c0);
                    return;
                }
                return;
            case 2:
                String str2 = (String) obj;
                if (oVar.M != null && str2 != null) {
                    oVar.i0.k(false);
                    if (y01.g(Uri.parse(str2), false, null)) {
                        rw rwVar = oVar.L;
                        if (rwVar != null) {
                            rwVar.a(true);
                        }
                        y01.m(oVar.M, str2, false, false, null);
                        return;
                    } else if (!y01.n(oVar.M, str2, false)) {
                        m mVar = oVar.v0[0];
                        if (mVar != null && mVar.getWebView() != null) {
                            oVar.v0[0].getWebView().loadUrl(str2);
                            return;
                        } else {
                            y01.p(str2);
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
            default:
                z01 z01Var = (z01) obj;
                if (oVar.M != null && z01Var != null) {
                    oVar.i0.k(false);
                    m mVar2 = oVar.v0[0];
                    if (mVar2 != null && mVar2.getWebView() != null) {
                        oVar.v0[0].getWebView().d(z01Var.c, z01Var.d);
                        return;
                    } else {
                        y01.p(z01Var.c);
                        return;
                    }
                }
                return;
        }
    }
}
