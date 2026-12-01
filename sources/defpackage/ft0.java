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
        c9a c9aVar;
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
                yk6 yk6Var = ((li6) obj).a0;
                if (z) {
                    yk6Var.c.setEditText((EditText) view);
                    yk6Var.c.setDispatchBackWhenEmpty(true);
                    return;
                }
                return;
            case 7:
                ry7 ry7Var = (ry7) obj;
                if (z) {
                    f = 1.0f;
                }
                ry7Var.b(f, f, true);
                return;
            case 8:
                ry7 ry7Var2 = ((ti6) obj).y;
                if (z) {
                    f = 1.0f;
                }
                ry7Var2.b(f, f, true);
                return;
            case 9:
                ry7 ry7Var3 = ((aj6) obj).b;
                if (z) {
                    f = 1.0f;
                }
                ry7Var3.b(f, f, true);
                return;
            case 10:
                yk6 yk6Var2 = ((dj6) obj).E;
                if (z) {
                    yk6Var2.c.setEditText((EditText) view);
                    yk6Var2.c.setDispatchBackWhenEmpty(true);
                    return;
                }
                return;
            case 11:
                ry7 ry7Var4 = ((nj6) obj).a;
                if (z) {
                    f = 1.0f;
                }
                ry7Var4.b(f, f, true);
                return;
            case 12:
                yk6 yk6Var3 = ((bk6) obj).v0;
                if (z) {
                    yk6Var3.c.setEditText((EditText) view);
                    yk6Var3.c.setDispatchBackWhenEmpty(true);
                    return;
                }
                return;
            case 13:
                ry7 ry7Var5 = ((xk6) obj).e;
                if (z) {
                    f = 1.0f;
                }
                ry7Var5.b(f, f, true);
                return;
            case 14:
                ((ka7) obj).k1.c(z, !TextUtils.isEmpty(ka7Var.l1.getText()));
                return;
            case 15:
                gq7 gq7Var = (gq7) obj;
                if (z && gq7Var.y != null) {
                    gq7Var.a1(true);
                    gq7Var.y.setCloseButtonVisible(true);
                    if (!gq7Var.y.r.isFocused()) {
                        gq7Var.y.r.requestFocus();
                    }
                    gl.F3(gq7Var.y.r);
                    return;
                }
                return;
            case 16:
                ry7 ry7Var6 = ((PasscodeActivity) obj).f;
                if (z) {
                    f = 1.0f;
                }
                ry7Var6.b(f, f, true);
                return;
            case 17:
                ((dr9) obj).o(z);
                return;
            case 18:
                ((c9a) obj).h1.c(z, !TextUtils.isEmpty(c9aVar.i1.getText()));
                return;
            case 19:
                lqb lqbVar = ((awb) obj).d;
                if (z) {
                    lqbVar.setText(gl.T2(ve6.M0(2131743829, null)));
                    return;
                } else {
                    lqbVar.setText(gl.T2(ve6.M0(2131743830, null)));
                    return;
                }
            case 20:
                ry7 ry7Var7 = ((TwoStepVerificationActivity) obj).w;
                if (z) {
                    f = 1.0f;
                }
                ry7Var7.b(f, f, true);
                return;
            default:
                p0d p0dVar = (p0d) obj;
                if (z) {
                    p0dVar.setError(false);
                    p0dVar.e();
                    String lowerCase = p0dVar.a.getText().toString().trim().toLowerCase();
                    if (lowerCase.isEmpty()) {
                        p0dVar.a();
                    } else {
                        p0dVar.f(lowerCase);
                    }
                } else {
                    p0dVar.a();
                    if (!p0dVar.w && !p0dVar.b()) {
                        p0dVar.setError(true);
                    }
                }
                p0dVar.d();
                return;
        }
    }
}
