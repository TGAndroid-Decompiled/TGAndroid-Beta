package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PasscodeActivity;
public final class pv0 implements View.OnFocusChangeListener {
    public final byte a;
    public final Object b;

    public pv0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onFocusChange(View view, boolean z) {
        ek7 ek7Var;
        ula ulaVar;
        byte b = this.a;
        float f = 0.0f;
        Object obj = this.b;
        switch (b) {
            case 0:
                sv0 sv0Var = ((vv0) obj).Z;
                if (z) {
                    f = 1.0f;
                }
                sv0Var.b(f, f, true);
                return;
            case 1:
                sv0 sv0Var2 = ((nm1) obj).N0;
                if (z) {
                    f = 1.0f;
                }
                sv0Var2.b(f, f, true);
                return;
            case 2:
                EditTextBoldCursor editTextBoldCursor = ((hr2) obj).c;
                if (!z && TextUtils.isEmpty(editTextBoldCursor.getText())) {
                    editTextBoldCursor.setText("0");
                    return;
                }
                return;
            case 3:
                EditTextBoldCursor editTextBoldCursor2 = ((jr2) obj).d;
                if (!z && TextUtils.isEmpty(editTextBoldCursor2.getText())) {
                    editTextBoldCursor2.setText("0");
                    return;
                }
                return;
            case 4:
                qc2 qc2Var = (qc2) obj;
                if (z) {
                    qc2Var.L(true);
                    Runnable runnable = qc2Var.k2;
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                qc2Var.K();
                return;
            case 5:
                eq3 eq3Var = (eq3) obj;
                if (z) {
                    eq3Var.c0.b(true);
                    return;
                }
                return;
            case 6:
                bv6 bv6Var = ((ns6) obj).d0;
                if (z) {
                    bv6Var.c.setEditText((EditText) view);
                    bv6Var.c.setDispatchBackWhenEmpty(true);
                    return;
                }
                return;
            case 7:
                da8 da8Var = (da8) obj;
                if (z) {
                    f = 1.0f;
                }
                da8Var.b(f, f, true);
                return;
            case 8:
                da8 da8Var2 = ((vs6) obj).y;
                if (z) {
                    f = 1.0f;
                }
                da8Var2.b(f, f, true);
                return;
            case 9:
                da8 da8Var3 = ((ct6) obj).b;
                if (z) {
                    f = 1.0f;
                }
                da8Var3.b(f, f, true);
                return;
            case 10:
                bv6 bv6Var2 = ((ft6) obj).H;
                if (z) {
                    bv6Var2.c.setEditText((EditText) view);
                    bv6Var2.c.setDispatchBackWhenEmpty(true);
                    return;
                }
                return;
            case 11:
                da8 da8Var4 = ((qt6) obj).a;
                if (z) {
                    f = 1.0f;
                }
                da8Var4.b(f, f, true);
                return;
            case 12:
                bv6 bv6Var3 = ((fu6) obj).y0;
                if (z) {
                    bv6Var3.c.setEditText((EditText) view);
                    bv6Var3.c.setDispatchBackWhenEmpty(true);
                    return;
                }
                return;
            case 13:
                da8 da8Var5 = ((av6) obj).e;
                if (z) {
                    f = 1.0f;
                }
                da8Var5.b(f, f, true);
                return;
            case 14:
                ((ek7) obj).n1.c(z, !TextUtils.isEmpty(ek7Var.o1.getText()));
                return;
            case 15:
                o08 o08Var = (o08) obj;
                if (z && o08Var.H != null) {
                    o08Var.Y1(true);
                    o08Var.H.setCloseButtonVisible(true);
                    if (!o08Var.H.r.isFocused()) {
                        o08Var.H.r.requestFocus();
                    }
                    cn.I3(o08Var.H.r);
                    return;
                }
                return;
            case 16:
                da8 da8Var6 = ((PasscodeActivity) obj).f;
                if (z) {
                    f = 1.0f;
                }
                da8Var6.b(f, f, true);
                return;
            case 17:
                ((v2a) obj).o(z);
                return;
            case 18:
                ((ula) obj).k1.c(z, !TextUtils.isEmpty(ulaVar.l1.getText()));
                return;
            case 19:
                m4c m4cVar = ((hac) obj).d;
                if (z) {
                    m4cVar.setText(cn.W2(uo6.M0(2131743633, null)));
                    return;
                } else {
                    m4cVar.setText(cn.W2(uo6.M0(2131743634, null)));
                    return;
                }
            case 20:
                lrc lrcVar = (lrc) obj;
                if (z) {
                    lrcVar.e0.setEditText((EditText) view);
                    lrcVar.e0.setDispatchBackWhenEmpty(true);
                    return;
                }
                return;
            default:
                nhd nhdVar = (nhd) obj;
                if (z) {
                    nhdVar.setError(false);
                    nhdVar.e();
                    String lowerCase = nhdVar.a.getText().toString().trim().toLowerCase();
                    if (lowerCase.isEmpty()) {
                        nhdVar.a();
                    } else {
                        nhdVar.f(lowerCase);
                    }
                } else {
                    nhdVar.a();
                    if (!nhdVar.w && !nhdVar.b()) {
                        nhdVar.setError(true);
                    }
                }
                nhdVar.d();
                return;
        }
    }
}
