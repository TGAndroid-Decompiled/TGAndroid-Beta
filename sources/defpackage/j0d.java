package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.ViewGroup;
import android.widget.ImageView;
import org.telegram.ui.m;
import org.telegram.ui.o;
public final class j0d implements TextWatcher {
    public final byte a;
    public final ViewGroup b;

    public j0d(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.b = viewGroup;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        boolean z;
        switch (this.a) {
            case 0:
                wu wuVar = (wu) this.b;
                ImageView imageView = wuVar.K;
                if (editable.length() > 0 && wuVar.U) {
                    z = true;
                } else {
                    z = false;
                }
                hm.P3(imageView, z, true);
                String obj = editable.toString();
                o oVar = wuVar.C0;
                String lowerCase = obj.toLowerCase();
                eh7 eh7Var = oVar.X0;
                if (eh7Var != null) {
                    hm.r(eh7Var);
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
                            mw0 webView = oVar.v0[0].getWebView();
                            webView.J = new yt(oVar, (byte) 7);
                            webView.findAllAsync("");
                            oVar.f0();
                        }
                    } else {
                        mVarArr[0].b.j1();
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
                        mw0 webView2 = oVar.v0[0].getWebView();
                        webView2.J = new yt(oVar, (byte) 7);
                        webView2.findAllAsync(lowerCase);
                        oVar.f0();
                        return;
                    }
                    return;
                }
                eh7 eh7Var2 = new eh7(oVar, lowerCase, i, (byte) 3);
                oVar.X0 = eh7Var2;
                hm.d3(eh7Var2, 400L);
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
                wh6 wh6Var = (wh6) this.b;
                uh6 uh6Var = wh6Var.y;
                if (wh6Var.x) {
                    wh6Var.removeCallbacks(uh6Var);
                    uh6Var.run();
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
