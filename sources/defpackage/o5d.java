package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.ViewGroup;
import android.widget.ImageView;
import org.telegram.ui.m;
import org.telegram.ui.o;
public final class o5d implements TextWatcher {
    public final byte a;
    public final ViewGroup b;

    public o5d(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.b = viewGroup;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        boolean z;
        switch (this.a) {
            case 0:
                ou ouVar = (ou) this.b;
                ImageView imageView = ouVar.K;
                if (editable.length() > 0 && ouVar.U) {
                    z = true;
                } else {
                    z = false;
                }
                ul.R3(imageView, z, true);
                String obj = editable.toString();
                o oVar = ouVar.C0;
                String lowerCase = obj.toLowerCase();
                wj7 wj7Var = oVar.X0;
                if (wj7Var != null) {
                    ul.r(wj7Var);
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
                            qw0 webView = oVar.v0[0].getWebView();
                            webView.J = new qt(oVar, (byte) 7);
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
                        qw0 webView2 = oVar.v0[0].getWebView();
                        webView2.J = new qt(oVar, (byte) 7);
                        webView2.findAllAsync(lowerCase);
                        oVar.f0();
                        return;
                    }
                    return;
                }
                wj7 wj7Var2 = new wj7(oVar, lowerCase, i, (byte) 3);
                oVar.X0 = wj7Var2;
                ul.f3(wj7Var2, 400L);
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
                ll6 ll6Var = (ll6) this.b;
                yk6 yk6Var = ll6Var.u0;
                if (ll6Var.t0) {
                    ll6Var.removeCallbacks(yk6Var);
                    yk6Var.run();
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
