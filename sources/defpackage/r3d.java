package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.ViewGroup;
import android.widget.ImageView;
import org.telegram.ui.m;
import org.telegram.ui.o;
public final class r3d implements TextWatcher {
    public final byte a;
    public final ViewGroup b;

    public r3d(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.b = viewGroup;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        boolean z;
        switch (this.a) {
            case 0:
                iu iuVar = (iu) this.b;
                ImageView imageView = iuVar.K;
                if (editable.length() > 0 && iuVar.U) {
                    z = true;
                } else {
                    z = false;
                }
                ol.Q3(imageView, z, true);
                String obj = editable.toString();
                o oVar = iuVar.C0;
                String lowerCase = obj.toLowerCase();
                ej7 ej7Var = oVar.X0;
                if (ej7Var != null) {
                    ol.r(ej7Var);
                    oVar.X0 = null;
                }
                if (TextUtils.isEmpty(lowerCase)) {
                    oVar.F.clear();
                    oVar.G = lowerCase;
                    oVar.v0[0].c.E.clear();
                    oVar.b0(false);
                    boolean e = oVar.v0[0].e();
                    m[] mVarArr = oVar.v0;
                    if (e) {
                        if (mVarArr[0].getWebView() != null) {
                            kw0 webView = oVar.v0[0].getWebView();
                            webView.J = new kt(oVar, (byte) 7);
                            webView.findAllAsync("");
                            oVar.f0();
                        }
                    } else {
                        mVarArr[0].b.m1();
                        oVar.U(0);
                    }
                    oVar.Y0 = -1;
                    return;
                }
                int i = oVar.Y0 + 1;
                oVar.Y0 = i;
                if (oVar.v0[0].e()) {
                    oVar.b0(true);
                    if (oVar.v0[0].getWebView() != null) {
                        kw0 webView2 = oVar.v0[0].getWebView();
                        webView2.J = new kt(oVar, (byte) 7);
                        webView2.findAllAsync(lowerCase);
                        oVar.f0();
                        return;
                    }
                    return;
                }
                ej7 ej7Var2 = new ej7(oVar, lowerCase, i, (byte) 3);
                oVar.X0 = ej7Var2;
                ol.e3(ej7Var2, 400L);
                return;
            default:
                return;
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        switch (this.a) {
            case 0:
                return;
            default:
                uk6 uk6Var = (uk6) this.b;
                hk6 hk6Var = uk6Var.u0;
                if (uk6Var.t0) {
                    uk6Var.removeCallbacks(hk6Var);
                    hk6Var.run();
                    return;
                }
                return;
        }
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.a;
    }

    private final void a(Editable editable) {
    }

    private final void b(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void c(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void d(int i, int i2, int i3, CharSequence charSequence) {
    }
}
