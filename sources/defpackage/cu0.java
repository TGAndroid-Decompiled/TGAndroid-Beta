package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PasscodeActivity;
public final class cu0 implements View.OnFocusChangeListener {
    public final byte a;
    public final Object b;

    public cu0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onFocusChange(View view, boolean z) {
        pd7 pd7Var;
        gda gdaVar;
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
                EditTextBoldCursor editTextBoldCursor = ((cp2) obj).c;
                if (!z && TextUtils.isEmpty(editTextBoldCursor.getText())) {
                    editTextBoldCursor.setText("0");
                    return;
                }
                return;
            case 3:
                EditTextBoldCursor editTextBoldCursor2 = ((ep2) obj).d;
                if (!z && TextUtils.isEmpty(editTextBoldCursor2.getText())) {
                    editTextBoldCursor2.setText("0");
                    return;
                }
                return;
            case 4:
                oa2 oa2Var = (oa2) obj;
                if (z) {
                    oa2Var.L(true);
                    Runnable runnable = oa2Var.h2;
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                oa2Var.K();
                return;
            case 5:
                om3 om3Var = (om3) obj;
                if (z) {
                    om3Var.Z.b(true);
                    return;
                }
                return;
            case 6:
                lo6 lo6Var = ((yl6) obj).a0;
                if (z) {
                    lo6Var.c.setEditText((EditText) view);
                    lo6Var.c.setDispatchBackWhenEmpty(true);
                    return;
                }
                return;
            case 7:
                y28 y28Var = (y28) obj;
                if (z) {
                    f = 1.0f;
                }
                y28Var.b(f, f, true);
                return;
            case 8:
                y28 y28Var2 = ((gm6) obj).y;
                if (z) {
                    f = 1.0f;
                }
                y28Var2.b(f, f, true);
                return;
            case 9:
                y28 y28Var3 = ((nm6) obj).b;
                if (z) {
                    f = 1.0f;
                }
                y28Var3.b(f, f, true);
                return;
            case 10:
                lo6 lo6Var2 = ((rm6) obj).E;
                if (z) {
                    lo6Var2.c.setEditText((EditText) view);
                    lo6Var2.c.setDispatchBackWhenEmpty(true);
                    return;
                }
                return;
            case 11:
                y28 y28Var4 = ((bn6) obj).a;
                if (z) {
                    f = 1.0f;
                }
                y28Var4.b(f, f, true);
                return;
            case 12:
                lo6 lo6Var3 = ((pn6) obj).v0;
                if (z) {
                    lo6Var3.c.setEditText((EditText) view);
                    lo6Var3.c.setDispatchBackWhenEmpty(true);
                    return;
                }
                return;
            case 13:
                y28 y28Var5 = ((ko6) obj).e;
                if (z) {
                    f = 1.0f;
                }
                y28Var5.b(f, f, true);
                return;
            case 14:
                ((pd7) obj).k1.c(z, !TextUtils.isEmpty(pd7Var.l1.getText()));
                return;
            case 15:
                nt7 nt7Var = (nt7) obj;
                if (z && nt7Var.E != null) {
                    nt7Var.R1(true);
                    nt7Var.E.setCloseButtonVisible(true);
                    if (!nt7Var.E.r.isFocused()) {
                        nt7Var.E.r.requestFocus();
                    }
                    bm.H3(nt7Var.E.r);
                    return;
                }
                return;
            case 16:
                y28 y28Var6 = ((PasscodeActivity) obj).f;
                if (z) {
                    f = 1.0f;
                }
                y28Var6.b(f, f, true);
                return;
            case 17:
                ((gv9) obj).o(z);
                return;
            case 18:
                ((gda) obj).h1.c(z, !TextUtils.isEmpty(gdaVar.i1.getText()));
                return;
            case 19:
                ovb ovbVar = ((h1c) obj).d;
                if (z) {
                    ovbVar.setText(bm.V2(ii6.M0(2131743740, null)));
                    return;
                } else {
                    ovbVar.setText(bm.V2(ii6.M0(2131743741, null)));
                    return;
                }
            case 20:
                vhc vhcVar = (vhc) obj;
                if (z) {
                    vhcVar.b0.setEditText((EditText) view);
                    vhcVar.b0.setDispatchBackWhenEmpty(true);
                    return;
                }
                return;
            default:
                y5d y5dVar = (y5d) obj;
                if (z) {
                    y5dVar.setError(false);
                    y5dVar.e();
                    String lowerCase = y5dVar.a.getText().toString().trim().toLowerCase();
                    if (lowerCase.isEmpty()) {
                        y5dVar.a();
                    } else {
                        y5dVar.f(lowerCase);
                    }
                } else {
                    y5dVar.a();
                    if (!y5dVar.w && !y5dVar.b()) {
                        y5dVar.setError(true);
                    }
                }
                y5dVar.d();
                return;
        }
    }
}
