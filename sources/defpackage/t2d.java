package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.ViewGroup;
import android.widget.ImageView;
import org.telegram.ui.m;
import org.telegram.ui.o;
public final class t2d implements TextWatcher {
    public final byte a;
    public final ViewGroup b;

    public t2d(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.b = viewGroup;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        boolean z;
        switch (this.a) {
            case 0:
                vt vtVar = (vt) this.b;
                ImageView imageView = vtVar.K;
                if (editable.length() > 0 && vtVar.U) {
                    z = true;
                } else {
                    z = false;
                }
                gl.Q3(imageView, z, true);
                String obj = editable.toString();
                o oVar = vtVar.C0;
                String lowerCase = obj.toLowerCase();
                li7 li7Var = oVar.X0;
                if (li7Var != null) {
                    gl.r(li7Var);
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
                            yv0 webView = oVar.v0[0].getWebView();
                            webView.J = new ws(oVar, (byte) 7);
                            webView.findAllAsync("");
                            oVar.f0();
                        }
                    } else {
                        mVarArr[0].b.l1();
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
                        yv0 webView2 = oVar.v0[0].getWebView();
                        webView2.J = new ws(oVar, (byte) 7);
                        webView2.findAllAsync(lowerCase);
                        oVar.f0();
                        return;
                    }
                    return;
                }
                li7 li7Var2 = new li7(oVar, lowerCase, i, (byte) 3);
                oVar.X0 = li7Var2;
                gl.e3(li7Var2, 400L);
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
                ak6 ak6Var = (ak6) this.b;
                nj6 nj6Var = ak6Var.u0;
                if (ak6Var.t0) {
                    ak6Var.removeCallbacks(nj6Var);
                    nj6Var.run();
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
