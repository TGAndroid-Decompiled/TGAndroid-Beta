package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class cu0 implements View.OnFocusChangeListener {
    public final byte a;
    public final Object b;

    public cu0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onFocusChange(View view, boolean z) {
        ad7 ad7Var;
        fca fcaVar;
        byte b = this.a;
        float f = 0.0f;
        Object obj = this.b;
        switch (b) {
            case 0:
                fu0 fu0Var = ((ju0) obj).W;
                if (z) {
                    f = 1.0f;
                }
                fu0Var.b(f, f, true);
                return;
            case 1:
                fu0 fu0Var2 = ((vk1) obj).K0;
                if (z) {
                    f = 1.0f;
                }
                fu0Var2.b(f, f, true);
                return;
            case 2:
                EditTextBoldCursor editTextBoldCursor = ((qo2) obj).c;
                if (!z && TextUtils.isEmpty(editTextBoldCursor.getText())) {
                    editTextBoldCursor.setText("0");
                    return;
                }
                return;
            case 3:
                EditTextBoldCursor editTextBoldCursor2 = ((so2) obj).d;
                if (!z && TextUtils.isEmpty(editTextBoldCursor2.getText())) {
                    editTextBoldCursor2.setText("0");
                    return;
                }
                return;
            case 4:
                na2 na2Var = (na2) obj;
                if (z) {
                    na2Var.L(true);
                    Runnable runnable = na2Var.h2;
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                na2Var.K();
                return;
            case 5:
                bm3 bm3Var = (bm3) obj;
                if (z) {
                    bm3Var.Z.b(true);
                    return;
                }
                return;
            case 6:
                nn6 nn6Var = ((al6) obj).a0;
                if (z) {
                    nn6Var.c.setEditText((EditText) view);
                    nn6Var.c.setDispatchBackWhenEmpty(true);
                    return;
                }
                return;
            case 7:
                c28 c28Var = (c28) obj;
                if (z) {
                    f = 1.0f;
                }
                c28Var.b(f, f, true);
                return;
            case 8:
                c28 c28Var2 = ((il6) obj).y;
                if (z) {
                    f = 1.0f;
                }
                c28Var2.b(f, f, true);
                return;
            case 9:
                c28 c28Var3 = ((pl6) obj).b;
                if (z) {
                    f = 1.0f;
                }
                c28Var3.b(f, f, true);
                return;
            case 10:
                nn6 nn6Var2 = ((tl6) obj).E;
                if (z) {
                    nn6Var2.c.setEditText((EditText) view);
                    nn6Var2.c.setDispatchBackWhenEmpty(true);
                    return;
                }
                return;
            case 11:
                c28 c28Var4 = ((dm6) obj).a;
                if (z) {
                    f = 1.0f;
                }
                c28Var4.b(f, f, true);
                return;
            case 12:
                nn6 nn6Var3 = ((rm6) obj).v0;
                if (z) {
                    nn6Var3.c.setEditText((EditText) view);
                    nn6Var3.c.setDispatchBackWhenEmpty(true);
                    return;
                }
                return;
            case 13:
                c28 c28Var5 = ((mn6) obj).e;
                if (z) {
                    f = 1.0f;
                }
                c28Var5.b(f, f, true);
                return;
            case 14:
                ((ad7) obj).k1.c(z, !TextUtils.isEmpty(ad7Var.l1.getText()));
                return;
            case 15:
                zs7 zs7Var = (zs7) obj;
                if (z && zs7Var.E != null) {
                    zs7Var.Q1(true);
                    zs7Var.E.setCloseButtonVisible(true);
                    if (!zs7Var.E.r.isFocused()) {
                        zs7Var.E.r.requestFocus();
                    }
                    bm.H3(zs7Var.E.r);
                    return;
                }
                return;
            case 16:
                c28 c28Var6 = ((PasscodeActivity) obj).f;
                if (z) {
                    f = 1.0f;
                }
                c28Var6.b(f, f, true);
                return;
            case 17:
                ((fu9) obj).o(z);
                return;
            case 18:
                ((fca) obj).h1.c(z, !TextUtils.isEmpty(fcaVar.i1.getText()));
                return;
            case 19:
                wtb wtbVar = ((mzb) obj).d;
                if (z) {
                    wtbVar.setText(bm.V2(kh6.M0(2131743770, null)));
                    return;
                } else {
                    wtbVar.setText(bm.V2(kh6.M0(2131743771, null)));
                    return;
                }
            case 20:
                c28 c28Var7 = ((TwoStepVerificationActivity) obj).w;
                if (z) {
                    f = 1.0f;
                }
                c28Var7.b(f, f, true);
                return;
            default:
                d4d d4dVar = (d4d) obj;
                if (z) {
                    d4dVar.setError(false);
                    d4dVar.e();
                    String lowerCase = d4dVar.a.getText().toString().trim().toLowerCase();
                    if (lowerCase.isEmpty()) {
                        d4dVar.a();
                    } else {
                        d4dVar.f(lowerCase);
                    }
                } else {
                    d4dVar.a();
                    if (!d4dVar.w && !d4dVar.b()) {
                        d4dVar.setError(true);
                    }
                }
                d4dVar.d();
                return;
        }
    }
}
