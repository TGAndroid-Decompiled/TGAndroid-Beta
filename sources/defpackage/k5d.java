package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.widget.ImageView;
import org.telegram.ui.m;
import org.telegram.ui.o;
public final class k5d implements TextWatcher {
    public final byte a;
    public final Object b;

    public k5d(Object obj, byte b) {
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
                l5d l5dVar = (l5d) obj;
                if (l5dVar.K && !TextUtils.equals(editable, l5dVar.L)) {
                    l5dVar.K = false;
                }
                l5dVar.r0();
                return;
            case 1:
                y5d y5dVar = (y5d) obj;
                if (y5dVar.w && !editable.toString().trim().toLowerCase().matches(".*\\s+.*") && y5dVar.b()) {
                    y5dVar.setError(false);
                }
                y5dVar.e();
                y5dVar.d();
                if (y5dVar.a.hasFocus()) {
                    y5dVar.f(editable.toString().trim().toLowerCase());
                }
                Runnable runnable = y5dVar.f;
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
                bm.S3(imageView, z, true);
                String obj2 = editable.toString();
                o oVar = tuVar.C0;
                String lowerCase = obj2.toLowerCase();
                ql7 ql7Var = oVar.X0;
                if (ql7Var != null) {
                    bm.r(ql7Var);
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
                            uw0 webView = oVar.v0[0].getWebView();
                            webView.J = new xt(oVar, (byte) 7);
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
                        uw0 webView2 = oVar.v0[0].getWebView();
                        webView2.J = new xt(oVar, (byte) 7);
                        webView2.findAllAsync(lowerCase);
                        oVar.f0();
                        return;
                    }
                    return;
                }
                ql7 ql7Var2 = new ql7(oVar, lowerCase, i, (byte) 3);
                oVar.X0 = ql7Var2;
                bm.g3(ql7Var2, 400L);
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
