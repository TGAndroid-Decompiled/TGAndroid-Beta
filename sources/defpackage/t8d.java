package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.widget.ImageView;
import org.telegram.ui.m;
import org.telegram.ui.o;
public final class t8d implements TextWatcher {
    public final byte a;
    public final Object b;

    public t8d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        boolean z;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                u8d u8dVar = (u8d) obj;
                if (u8dVar.K && !TextUtils.equals(editable, u8dVar.L)) {
                    u8dVar.K = false;
                }
                u8dVar.s0();
                return;
            case 1:
                h9d h9dVar = (h9d) obj;
                if (h9dVar.w && !editable.toString().trim().toLowerCase().matches(".*\\s+.*") && h9dVar.b()) {
                    h9dVar.setError(false);
                }
                h9dVar.e();
                h9dVar.d();
                if (h9dVar.a.hasFocus()) {
                    h9dVar.f(editable.toString().trim().toLowerCase());
                }
                Runnable runnable = h9dVar.f;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            default:
                tu tuVar = (tu) obj;
                ImageView imageView = tuVar.K;
                if (editable.length() > 0 && tuVar.U) {
                    z = true;
                } else {
                    z = false;
                }
                bm.T3(imageView, z, true);
                String obj2 = editable.toString();
                o oVar = tuVar.C0;
                String lowerCase = obj2.toLowerCase();
                um7 um7Var = oVar.X0;
                if (um7Var != null) {
                    bm.r(um7Var);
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
                            webView.J = new xt(oVar, (byte) 7);
                            webView.findAllAsync("");
                            oVar.f0();
                        }
                    } else {
                        mVarArr[0].b.n1();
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
                        webView2.J = new xt(oVar, (byte) 7);
                        webView2.findAllAsync(lowerCase);
                        oVar.f0();
                        return;
                    }
                    return;
                }
                um7 um7Var2 = new um7(oVar, lowerCase, i, (byte) 3);
                oVar.X0 = um7Var2;
                bm.h3(um7Var2, 400L);
                return;
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.a;
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.a;
    }

    private final void a(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void b(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void c(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void d(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void e(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void f(int i, int i2, int i3, CharSequence charSequence) {
    }
}
