package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class st0 implements View.OnFocusChangeListener {
    public final byte a;
    public final Object b;

    public st0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onFocusChange(View view, boolean z) {
        pb7 pb7Var;
        aba abaVar;
        byte b = this.a;
        float f = 0.0f;
        Object obj = this.b;
        switch (b) {
            case 0:
                vt0 vt0Var = ((zt0) obj).W;
                if (z) {
                    f = 1.0f;
                }
                vt0Var.b(f, f, true);
                return;
            case 1:
                vt0 vt0Var2 = ((jk1) obj).K0;
                if (z) {
                    f = 1.0f;
                }
                vt0Var2.b(f, f, true);
                return;
            case 2:
                EditTextBoldCursor editTextBoldCursor = ((ho2) obj).c;
                if (!z && TextUtils.isEmpty(editTextBoldCursor.getText())) {
                    editTextBoldCursor.setText("0");
                    return;
                }
                return;
            case 3:
                EditTextBoldCursor editTextBoldCursor2 = ((jo2) obj).d;
                if (!z && TextUtils.isEmpty(editTextBoldCursor2.getText())) {
                    editTextBoldCursor2.setText("0");
                    return;
                }
                return;
            case 4:
                ea2 ea2Var = (ea2) obj;
                if (z) {
                    ea2Var.L(true);
                    Runnable runnable = ea2Var.h2;
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                ea2Var.K();
                return;
            case 5:
                rl3 rl3Var = (rl3) obj;
                if (z) {
                    rl3Var.Z.b(true);
                    return;
                }
                return;
            case 6:
                dm6 dm6Var = ((qj6) obj).a0;
                if (z) {
                    dm6Var.c.setEditText((EditText) view);
                    dm6Var.c.setDispatchBackWhenEmpty(true);
                    return;
                }
                return;
            case 7:
                q08 q08Var = (q08) obj;
                if (z) {
                    f = 1.0f;
                }
                q08Var.b(f, f, true);
                return;
            case 8:
                q08 q08Var2 = ((yj6) obj).y;
                if (z) {
                    f = 1.0f;
                }
                q08Var2.b(f, f, true);
                return;
            case 9:
                q08 q08Var3 = ((fk6) obj).b;
                if (z) {
                    f = 1.0f;
                }
                q08Var3.b(f, f, true);
                return;
            case 10:
                dm6 dm6Var2 = ((ik6) obj).E;
                if (z) {
                    dm6Var2.c.setEditText((EditText) view);
                    dm6Var2.c.setDispatchBackWhenEmpty(true);
                    return;
                }
                return;
            case 11:
                q08 q08Var4 = ((sk6) obj).a;
                if (z) {
                    f = 1.0f;
                }
                q08Var4.b(f, f, true);
                return;
            case 12:
                dm6 dm6Var3 = ((gl6) obj).v0;
                if (z) {
                    dm6Var3.c.setEditText((EditText) view);
                    dm6Var3.c.setDispatchBackWhenEmpty(true);
                    return;
                }
                return;
            case 13:
                q08 q08Var5 = ((cm6) obj).e;
                if (z) {
                    f = 1.0f;
                }
                q08Var5.b(f, f, true);
                return;
            case 14:
                ((pb7) obj).k1.c(z, !TextUtils.isEmpty(pb7Var.l1.getText()));
                return;
            case 15:
                lr7 lr7Var = (lr7) obj;
                if (z && lr7Var.E != null) {
                    lr7Var.K1(true);
                    lr7Var.E.setCloseButtonVisible(true);
                    if (!lr7Var.E.r.isFocused()) {
                        lr7Var.E.r.requestFocus();
                    }
                    pl.G3(lr7Var.E.r);
                    return;
                }
                return;
            case 16:
                q08 q08Var6 = ((PasscodeActivity) obj).f;
                if (z) {
                    f = 1.0f;
                }
                q08Var6.b(f, f, true);
                return;
            case 17:
                ((zs9) obj).o(z);
                return;
            case 18:
                ((aba) obj).h1.c(z, !TextUtils.isEmpty(abaVar.i1.getText()));
                return;
            case 19:
                tsb tsbVar = ((lyb) obj).d;
                if (z) {
                    tsbVar.setText(pl.U2(ag6.M0(2131743778, null)));
                    return;
                } else {
                    tsbVar.setText(pl.U2(ag6.M0(2131743779, null)));
                    return;
                }
            case 20:
                q08 q08Var7 = ((TwoStepVerificationActivity) obj).w;
                if (z) {
                    f = 1.0f;
                }
                q08Var7.b(f, f, true);
                return;
            default:
                b3d b3dVar = (b3d) obj;
                if (z) {
                    b3dVar.setError(false);
                    b3dVar.e();
                    String lowerCase = b3dVar.a.getText().toString().trim().toLowerCase();
                    if (lowerCase.isEmpty()) {
                        b3dVar.a();
                    } else {
                        b3dVar.f(lowerCase);
                    }
                } else {
                    b3dVar.a();
                    if (!b3dVar.w && !b3dVar.b()) {
                        b3dVar.setError(true);
                    }
                }
                b3dVar.d();
                return;
        }
    }
}
