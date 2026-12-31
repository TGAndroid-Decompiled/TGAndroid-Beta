package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PasscodeActivity;
public final class au0 implements View.OnFocusChangeListener {
    public final byte a;
    public final Object b;

    public au0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onFocusChange(View view, boolean z) {
        ga7 ga7Var;
        c8a c8aVar;
        byte b = this.a;
        float f = 0.0f;
        Object obj = this.b;
        switch (b) {
            case 0:
                du0 du0Var = ((gu0) obj).Z;
                if (z) {
                    f = 1.0f;
                }
                du0Var.b(f, f, true);
                return;
            case 1:
                du0 du0Var2 = ((gk1) obj).N0;
                if (z) {
                    f = 1.0f;
                }
                du0Var2.b(f, f, true);
                return;
            case 2:
                EditTextBoldCursor editTextBoldCursor = ((zm2) obj).c;
                if (!z && TextUtils.isEmpty(editTextBoldCursor.getText())) {
                    editTextBoldCursor.setText("0");
                    return;
                }
                return;
            case 3:
                EditTextBoldCursor editTextBoldCursor2 = ((bn2) obj).d;
                if (!z && TextUtils.isEmpty(editTextBoldCursor2.getText())) {
                    editTextBoldCursor2.setText("0");
                    return;
                }
                return;
            case 4:
                c92 c92Var = (c92) obj;
                if (z) {
                    c92Var.L(true);
                    Runnable runnable = c92Var.k2;
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                c92Var.K();
                return;
            case 5:
                jl3 jl3Var = (jl3) obj;
                if (z) {
                    jl3Var.c0.b(true);
                    return;
                }
                return;
            case 6:
                tl6 tl6Var = ((ej6) obj).d0;
                if (z) {
                    tl6Var.c.setEditText((EditText) view);
                    tl6Var.c.setDispatchBackWhenEmpty(true);
                    return;
                }
                return;
            case 7:
                m08 m08Var = (m08) obj;
                if (z) {
                    f = 1.0f;
                }
                m08Var.b(f, f, true);
                return;
            case 8:
                m08 m08Var2 = ((nj6) obj).y;
                if (z) {
                    f = 1.0f;
                }
                m08Var2.b(f, f, true);
                return;
            case 9:
                m08 m08Var3 = ((vj6) obj).b;
                if (z) {
                    f = 1.0f;
                }
                m08Var3.b(f, f, true);
                return;
            case 10:
                tl6 tl6Var2 = ((yj6) obj).H;
                if (z) {
                    tl6Var2.c.setEditText((EditText) view);
                    tl6Var2.c.setDispatchBackWhenEmpty(true);
                    return;
                }
                return;
            case 11:
                m08 m08Var4 = ((kk6) obj).a;
                if (z) {
                    f = 1.0f;
                }
                m08Var4.b(f, f, true);
                return;
            case 12:
                tl6 tl6Var3 = ((yk6) obj).y0;
                if (z) {
                    tl6Var3.c.setEditText((EditText) view);
                    tl6Var3.c.setDispatchBackWhenEmpty(true);
                    return;
                }
                return;
            case 13:
                m08 m08Var5 = ((sl6) obj).e;
                if (z) {
                    f = 1.0f;
                }
                m08Var5.b(f, f, true);
                return;
            case 14:
                ((ga7) obj).n1.c(z, !TextUtils.isEmpty(ga7Var.o1.getText()));
                return;
            case 15:
                rq7 rq7Var = (rq7) obj;
                if (z && rq7Var.H != null) {
                    rq7Var.Y1(true);
                    rq7Var.H.setCloseButtonVisible(true);
                    if (!rq7Var.H.r.isFocused()) {
                        rq7Var.H.r.requestFocus();
                    }
                    pm.J3(rq7Var.H.r);
                    return;
                }
                return;
            case 16:
                m08 m08Var6 = ((PasscodeActivity) obj).f;
                if (z) {
                    f = 1.0f;
                }
                m08Var6.b(f, f, true);
                return;
            case 17:
                ((cq9) obj).o(z);
                return;
            case 18:
                ((c8a) obj).k1.c(z, !TextUtils.isEmpty(c8aVar.l1.getText()));
                return;
            case 19:
                hse hseVar = ((uxe) obj).d;
                if (z) {
                    hseVar.setText(pm.X2(rf6.M0(2131743597, null)));
                    return;
                } else {
                    hseVar.setText(pm.X2(rf6.M0(2131743598, null)));
                    return;
                }
            case 20:
                nef nefVar = (nef) obj;
                if (z) {
                    nefVar.e0.setEditText((EditText) view);
                    nefVar.e0.setDispatchBackWhenEmpty(true);
                    return;
                }
                return;
            default:
                d4g d4gVar = (d4g) obj;
                if (z) {
                    d4gVar.setError(false);
                    d4gVar.e();
                    String lowerCase = d4gVar.a.getText().toString().trim().toLowerCase();
                    if (lowerCase.isEmpty()) {
                        d4gVar.a();
                    } else {
                        d4gVar.f(lowerCase);
                    }
                } else {
                    d4gVar.a();
                    if (!d4gVar.w && !d4gVar.b()) {
                        d4gVar.setError(true);
                    }
                }
                d4gVar.d();
                return;
        }
    }
}
