package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.widget.ImageView;
import org.telegram.ui.m;
import org.telegram.ui.o;
public final class ufd implements TextWatcher {
    public final byte a;
    public final Object b;

    public ufd(Object obj, byte b) {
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
                vfd vfdVar = (vfd) obj;
                if (vfdVar.N && !TextUtils.equals(editable, vfdVar.O)) {
                    vfdVar.N = false;
                }
                vfdVar.x0();
                return;
            case 1:
                igd igdVar = (igd) obj;
                if (igdVar.w && !editable.toString().trim().toLowerCase().matches(".*\\s+.*") && igdVar.b()) {
                    igdVar.setError(false);
                }
                igdVar.e();
                igdVar.d();
                if (igdVar.a.hasFocus()) {
                    igdVar.f(editable.toString().trim().toLowerCase());
                }
                Runnable runnable = igdVar.f;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            default:
                vu vuVar = (vu) obj;
                ImageView imageView = vuVar.N;
                if (editable.length() > 0 && vuVar.a0) {
                    z = true;
                } else {
                    z = false;
                }
                cm.S3(imageView, z, true);
                String obj2 = editable.toString();
                o oVar = vuVar.F0;
                String lowerCase = obj2.toLowerCase();
                ir7 ir7Var = oVar.a1;
                if (ir7Var != null) {
                    cm.r(ir7Var);
                    oVar.a1 = null;
                }
                if (TextUtils.isEmpty(lowerCase)) {
                    oVar.I.clear();
                    oVar.J = lowerCase;
                    oVar.y0[0].c.H.clear();
                    oVar.b0(false);
                    boolean e = oVar.y0[0].e();
                    m[] mVarArr = oVar.y0;
                    if (e) {
                        if (mVarArr[0].getWebView() != null) {
                            ix0 webView = oVar.y0[0].getWebView();
                            webView.M = new zt(oVar, (byte) 7);
                            webView.findAllAsync("");
                            oVar.f0();
                        }
                    } else {
                        mVarArr[0].b.m1();
                        oVar.U(0);
                    }
                    oVar.b1 = -1;
                    return;
                }
                int i = oVar.b1 + 1;
                oVar.b1 = i;
                if (oVar.y0[0].e()) {
                    oVar.b0(true);
                    if (oVar.y0[0].getWebView() != null) {
                        ix0 webView2 = oVar.y0[0].getWebView();
                        webView2.M = new zt(oVar, (byte) 7);
                        webView2.findAllAsync(lowerCase);
                        oVar.f0();
                        return;
                    }
                    return;
                }
                ir7 ir7Var2 = new ir7(oVar, lowerCase, i, (byte) 3);
                oVar.a1 = ir7Var2;
                cm.g3(ir7Var2, 400L);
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
