package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PasscodeActivity;
public final class lv0 implements View.OnFocusChangeListener {
    public final byte a;
    public final Object b;

    public lv0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onFocusChange(View view, boolean z) {
        jk7 jk7Var;
        mma mmaVar;
        byte b = this.a;
        float f = 0.0f;
        Object obj = this.b;
        switch (b) {
            case 0:
                ov0 ov0Var = ((rv0) obj).Z;
                if (z) {
                    f = 1.0f;
                }
                ov0Var.b(f, f, true);
                return;
            case 1:
                ov0 ov0Var2 = ((jm1) obj).N0;
                if (z) {
                    f = 1.0f;
                }
                ov0Var2.b(f, f, true);
                return;
            case 2:
                EditTextBoldCursor editTextBoldCursor = ((br2) obj).c;
                if (!z && TextUtils.isEmpty(editTextBoldCursor.getText())) {
                    editTextBoldCursor.setText("0");
                    return;
                }
                return;
            case 3:
                EditTextBoldCursor editTextBoldCursor2 = ((dr2) obj).d;
                if (!z && TextUtils.isEmpty(editTextBoldCursor2.getText())) {
                    editTextBoldCursor2.setText("0");
                    return;
                }
                return;
            case 4:
                kc2 kc2Var = (kc2) obj;
                if (z) {
                    kc2Var.L(true);
                    Runnable runnable = kc2Var.k2;
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                kc2Var.K();
                return;
            case 5:
                zp3 zp3Var = (zp3) obj;
                if (z) {
                    zp3Var.c0.b(true);
                    return;
                }
                return;
            case 6:
                xu6 xu6Var = ((js6) obj).d0;
                if (z) {
                    xu6Var.c.setEditText((EditText) view);
                    xu6Var.c.setDispatchBackWhenEmpty(true);
                    return;
                }
                return;
            case 7:
                wa8 wa8Var = (wa8) obj;
                if (z) {
                    f = 1.0f;
                }
                wa8Var.b(f, f, true);
                return;
            case 8:
                wa8 wa8Var2 = ((rs6) obj).y;
                if (z) {
                    f = 1.0f;
                }
                wa8Var2.b(f, f, true);
                return;
            case 9:
                wa8 wa8Var3 = ((ys6) obj).b;
                if (z) {
                    f = 1.0f;
                }
                wa8Var3.b(f, f, true);
                return;
            case 10:
                xu6 xu6Var2 = ((bt6) obj).H;
                if (z) {
                    xu6Var2.c.setEditText((EditText) view);
                    xu6Var2.c.setDispatchBackWhenEmpty(true);
                    return;
                }
                return;
            case 11:
                wa8 wa8Var4 = ((mt6) obj).a;
                if (z) {
                    f = 1.0f;
                }
                wa8Var4.b(f, f, true);
                return;
            case 12:
                xu6 xu6Var3 = ((cu6) obj).y0;
                if (z) {
                    xu6Var3.c.setEditText((EditText) view);
                    xu6Var3.c.setDispatchBackWhenEmpty(true);
                    return;
                }
                return;
            case 13:
                wa8 wa8Var5 = ((wu6) obj).e;
                if (z) {
                    f = 1.0f;
                }
                wa8Var5.b(f, f, true);
                return;
            case 14:
                ((jk7) obj).n1.c(z, !TextUtils.isEmpty(jk7Var.o1.getText()));
                return;
            case 15:
                y08 y08Var = (y08) obj;
                if (z && y08Var.H != null) {
                    y08Var.Y1(true);
                    y08Var.H.setCloseButtonVisible(true);
                    if (!y08Var.H.r.isFocused()) {
                        y08Var.H.r.requestFocus();
                    }
                    an.J3(y08Var.H.r);
                    return;
                }
                return;
            case 16:
                wa8 wa8Var6 = ((PasscodeActivity) obj).f;
                if (z) {
                    f = 1.0f;
                }
                wa8Var6.b(f, f, true);
                return;
            case 17:
                ((p3a) obj).o(z);
                return;
            case 18:
                ((mma) obj).k1.c(z, !TextUtils.isEmpty(mmaVar.l1.getText()));
                return;
            case 19:
                xod xodVar = ((tud) obj).d;
                if (z) {
                    xodVar.setText(an.X2(qo6.M0(2131743633, null)));
                    return;
                } else {
                    xodVar.setText(an.X2(qo6.M0(2131743634, null)));
                    return;
                }
            case 20:
                ybe ybeVar = (ybe) obj;
                if (z) {
                    ybeVar.e0.setEditText((EditText) view);
                    ybeVar.e0.setDispatchBackWhenEmpty(true);
                    return;
                }
                return;
            default:
                e2f e2fVar = (e2f) obj;
                if (z) {
                    e2fVar.setError(false);
                    e2fVar.e();
                    String lowerCase = e2fVar.a.getText().toString().trim().toLowerCase();
                    if (lowerCase.isEmpty()) {
                        e2fVar.a();
                    } else {
                        e2fVar.f(lowerCase);
                    }
                } else {
                    e2fVar.a();
                    if (!e2fVar.w && !e2fVar.b()) {
                        e2fVar.setError(true);
                    }
                }
                e2fVar.d();
                return;
        }
    }
}
