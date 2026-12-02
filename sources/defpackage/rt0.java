package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class rt0 implements View.OnFocusChangeListener {
    public final byte a;
    public final Object b;

    public rt0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onFocusChange(View view, boolean z) {
        db7 db7Var;
        s9a s9aVar;
        byte b = this.a;
        float f = 0.0f;
        Object obj = this.b;
        switch (b) {
            case 0:
                ut0 ut0Var = ((yt0) obj).W;
                if (z) {
                    f = 1.0f;
                }
                ut0Var.b(f, f, true);
                return;
            case 1:
                ut0 ut0Var2 = ((jk1) obj).K0;
                if (z) {
                    f = 1.0f;
                }
                ut0Var2.b(f, f, true);
                return;
            case 2:
                EditTextBoldCursor editTextBoldCursor = ((ho2) obj).c;
                if (!z && TextUtils.isEmpty(editTextBoldCursor.getText())) {
                    editTextBoldCursor.setText("0");
                    return;
                }
                return;
            case 3:
                EditTextBoldCursor editTextBoldCursor2 = ((io2) obj).d;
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
                sl6 sl6Var = ((fj6) obj).a0;
                if (z) {
                    sl6Var.c.setEditText((EditText) view);
                    sl6Var.c.setDispatchBackWhenEmpty(true);
                    return;
                }
                return;
            case 7:
                iz7 iz7Var = (iz7) obj;
                if (z) {
                    f = 1.0f;
                }
                iz7Var.b(f, f, true);
                return;
            case 8:
                iz7 iz7Var2 = ((nj6) obj).y;
                if (z) {
                    f = 1.0f;
                }
                iz7Var2.b(f, f, true);
                return;
            case 9:
                iz7 iz7Var3 = ((uj6) obj).b;
                if (z) {
                    f = 1.0f;
                }
                iz7Var3.b(f, f, true);
                return;
            case 10:
                sl6 sl6Var2 = ((xj6) obj).E;
                if (z) {
                    sl6Var2.c.setEditText((EditText) view);
                    sl6Var2.c.setDispatchBackWhenEmpty(true);
                    return;
                }
                return;
            case 11:
                iz7 iz7Var4 = ((hk6) obj).a;
                if (z) {
                    f = 1.0f;
                }
                iz7Var4.b(f, f, true);
                return;
            case 12:
                sl6 sl6Var3 = ((vk6) obj).v0;
                if (z) {
                    sl6Var3.c.setEditText((EditText) view);
                    sl6Var3.c.setDispatchBackWhenEmpty(true);
                    return;
                }
                return;
            case 13:
                iz7 iz7Var5 = ((rl6) obj).e;
                if (z) {
                    f = 1.0f;
                }
                iz7Var5.b(f, f, true);
                return;
            case 14:
                ((db7) obj).k1.c(z, !TextUtils.isEmpty(db7Var.l1.getText()));
                return;
            case 15:
                xq7 xq7Var = (xq7) obj;
                if (z && xq7Var.E != null) {
                    xq7Var.n1(true);
                    xq7Var.E.setCloseButtonVisible(true);
                    if (!xq7Var.E.r.isFocused()) {
                        xq7Var.E.r.requestFocus();
                    }
                    ol.F3(xq7Var.E.r);
                    return;
                }
                return;
            case 16:
                iz7 iz7Var6 = ((PasscodeActivity) obj).f;
                if (z) {
                    f = 1.0f;
                }
                iz7Var6.b(f, f, true);
                return;
            case 17:
                ((ur9) obj).o(z);
                return;
            case 18:
                ((s9a) obj).h1.c(z, !TextUtils.isEmpty(s9aVar.i1.getText()));
                return;
            case 19:
                grb grbVar = ((vwb) obj).d;
                if (z) {
                    grbVar.setText(ol.T2(pf6.M0(2131743823, null)));
                    return;
                } else {
                    grbVar.setText(ol.T2(pf6.M0(2131743824, null)));
                    return;
                }
            case 20:
                iz7 iz7Var7 = ((TwoStepVerificationActivity) obj).w;
                if (z) {
                    f = 1.0f;
                }
                iz7Var7.b(f, f, true);
                return;
            default:
                l1d l1dVar = (l1d) obj;
                if (z) {
                    l1dVar.setError(false);
                    l1dVar.e();
                    String lowerCase = l1dVar.a.getText().toString().trim().toLowerCase();
                    if (lowerCase.isEmpty()) {
                        l1dVar.a();
                    } else {
                        l1dVar.f(lowerCase);
                    }
                } else {
                    l1dVar.a();
                    if (!l1dVar.w && !l1dVar.b()) {
                        l1dVar.setError(true);
                    }
                }
                l1dVar.d();
                return;
        }
    }
}
