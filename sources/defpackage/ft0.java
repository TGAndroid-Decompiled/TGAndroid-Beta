package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class ft0 implements View.OnFocusChangeListener {
    public final byte a;
    public final Object b;

    public ft0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onFocusChange(View view, boolean z) {
        ka7 ka7Var;
        z8a z8aVar;
        byte b = this.a;
        float f = 0.0f;
        Object obj = this.b;
        switch (b) {
            case 0:
                it0 it0Var = ((mt0) obj).W;
                if (z) {
                    f = 1.0f;
                }
                it0Var.b(f, f, true);
                return;
            case 1:
                it0 it0Var2 = ((wj1) obj).K0;
                if (z) {
                    f = 1.0f;
                }
                it0Var2.b(f, f, true);
                return;
            case 2:
                EditTextBoldCursor editTextBoldCursor = ((tn2) obj).c;
                if (!z && TextUtils.isEmpty(editTextBoldCursor.getText())) {
                    editTextBoldCursor.setText("0");
                    return;
                }
                return;
            case 3:
                EditTextBoldCursor editTextBoldCursor2 = ((un2) obj).d;
                if (!z && TextUtils.isEmpty(editTextBoldCursor2.getText())) {
                    editTextBoldCursor2.setText("0");
                    return;
                }
                return;
            case 4:
                r92 r92Var = (r92) obj;
                if (z) {
                    r92Var.K(true);
                    Runnable runnable = r92Var.h2;
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                r92Var.J();
                return;
            case 5:
                yk3 yk3Var = (yk3) obj;
                if (z) {
                    yk3Var.Z.b(true);
                    return;
                }
                return;
            case 6:
                xk6 xk6Var = ((ki6) obj).a0;
                if (z) {
                    xk6Var.c.setEditText((EditText) view);
                    xk6Var.c.setDispatchBackWhenEmpty(true);
                    return;
                }
                return;
            case 7:
                oy7 oy7Var = (oy7) obj;
                if (z) {
                    f = 1.0f;
                }
                oy7Var.b(f, f, true);
                return;
            case 8:
                oy7 oy7Var2 = ((si6) obj).y;
                if (z) {
                    f = 1.0f;
                }
                oy7Var2.b(f, f, true);
                return;
            case 9:
                oy7 oy7Var3 = ((zi6) obj).b;
                if (z) {
                    f = 1.0f;
                }
                oy7Var3.b(f, f, true);
                return;
            case 10:
                xk6 xk6Var2 = ((cj6) obj).E;
                if (z) {
                    xk6Var2.c.setEditText((EditText) view);
                    xk6Var2.c.setDispatchBackWhenEmpty(true);
                    return;
                }
                return;
            case 11:
                oy7 oy7Var4 = ((mj6) obj).a;
                if (z) {
                    f = 1.0f;
                }
                oy7Var4.b(f, f, true);
                return;
            case 12:
                xk6 xk6Var3 = ((ak6) obj).v0;
                if (z) {
                    xk6Var3.c.setEditText((EditText) view);
                    xk6Var3.c.setDispatchBackWhenEmpty(true);
                    return;
                }
                return;
            case 13:
                oy7 oy7Var5 = ((wk6) obj).e;
                if (z) {
                    f = 1.0f;
                }
                oy7Var5.b(f, f, true);
                return;
            case 14:
                ((ka7) obj).k1.c(z, !TextUtils.isEmpty(ka7Var.l1.getText()));
                return;
            case 15:
                dq7 dq7Var = (dq7) obj;
                if (z && dq7Var.y != null) {
                    dq7Var.Y0(true);
                    dq7Var.y.setCloseButtonVisible(true);
                    if (!dq7Var.y.r.isFocused()) {
                        dq7Var.y.r.requestFocus();
                    }
                    gl.F3(dq7Var.y.r);
                    return;
                }
                return;
            case 16:
                oy7 oy7Var6 = ((PasscodeActivity) obj).f;
                if (z) {
                    f = 1.0f;
                }
                oy7Var6.b(f, f, true);
                return;
            case 17:
                ((ar9) obj).o(z);
                return;
            case 18:
                ((z8a) obj).h1.c(z, !TextUtils.isEmpty(z8aVar.i1.getText()));
                return;
            case 19:
                iqb iqbVar = ((xvb) obj).d;
                if (z) {
                    iqbVar.setText(gl.T2(ue6.M0(2131743829, null)));
                    return;
                } else {
                    iqbVar.setText(gl.T2(ue6.M0(2131743830, null)));
                    return;
                }
            case 20:
                oy7 oy7Var7 = ((TwoStepVerificationActivity) obj).w;
                if (z) {
                    f = 1.0f;
                }
                oy7Var7.b(f, f, true);
                return;
            default:
                m0d m0dVar = (m0d) obj;
                if (z) {
                    m0dVar.setError(false);
                    m0dVar.e();
                    String lowerCase = m0dVar.a.getText().toString().trim().toLowerCase();
                    if (lowerCase.isEmpty()) {
                        m0dVar.a();
                    } else {
                        m0dVar.f(lowerCase);
                    }
                } else {
                    m0dVar.a();
                    if (!m0dVar.w && !m0dVar.b()) {
                        m0dVar.setError(true);
                    }
                }
                m0dVar.d();
                return;
        }
    }
}
