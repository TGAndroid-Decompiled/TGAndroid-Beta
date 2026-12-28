package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import org.telegram.ui.k;
import org.telegram.ui.l;
public final class gu implements d8f {
    public final byte a;
    public final l b;

    public gu(l lVar, byte b) {
        this.a = b;
        this.b = lVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        l lVar = this.b;
        switch (b) {
            case 0:
                a6 a6Var = lVar.u0;
                float f = -((Integer) obj).intValue();
                lVar.t0 = f;
                a6Var.setTranslationY(((1.0f - lVar.d1) * nm.M(51.0f)) + f);
                return;
            case 1:
                String str = (String) obj;
                if (!TextUtils.isEmpty(str)) {
                    lVar.l0.f0.setText(str);
                    wc wcVar = lVar.l0.f0;
                    wcVar.setSelection(wcVar.getText().length());
                    nm.J3(lVar.l0.f0);
                    return;
                }
                return;
            case 2:
                String str2 = (String) obj;
                if (lVar.P != null && str2 != null) {
                    lVar.l0.k(false);
                    if (e21.g(Uri.parse(str2), false, null)) {
                        ay ayVar = lVar.O;
                        if (ayVar != null) {
                            ayVar.a(true);
                        }
                        e21.m(lVar.P, str2, false, false, null);
                        return;
                    } else if (!e21.n(lVar.P, str2, false)) {
                        k kVar = lVar.y0[0];
                        if (kVar != null && kVar.getWebView() != null) {
                            lVar.y0[0].getWebView().loadUrl(str2);
                            return;
                        } else {
                            e21.p(str2);
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
            default:
                f21 f21Var = (f21) obj;
                if (lVar.P != null && f21Var != null) {
                    lVar.l0.k(false);
                    k kVar2 = lVar.y0[0];
                    if (kVar2 != null && kVar2.getWebView() != null) {
                        lVar.y0[0].getWebView().d(f21Var.c, f21Var.d);
                        return;
                    } else {
                        e21.p(f21Var.c);
                        return;
                    }
                }
                return;
        }
    }
}
