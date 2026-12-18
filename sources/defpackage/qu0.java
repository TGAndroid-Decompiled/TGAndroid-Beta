package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PasscodeActivity;
public final class qu0 implements View.OnFocusChangeListener {
    public final byte a;
    public final Object b;

    public qu0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onFocusChange(View view, boolean z) {
        hj7 hj7Var;
        dla dlaVar;
        byte b = this.a;
        float f = 0.0f;
        Object obj = this.b;
        switch (b) {
            case 0:
                tu0 tu0Var = ((xu0) obj).Z;
                if (z) {
                    f = 1.0f;
                }
                tu0Var.b(f, f, true);
                return;
            case 1:
                tu0 tu0Var2 = ((rl1) obj).N0;
                if (z) {
                    f = 1.0f;
                }
                tu0Var2.b(f, f, true);
                return;
            case 2:
                EditTextBoldCursor editTextBoldCursor = ((gq2) obj).c;
                if (!z && TextUtils.isEmpty(editTextBoldCursor.getText())) {
                    editTextBoldCursor.setText("0");
                    return;
                }
                return;
            case 3:
                EditTextBoldCursor editTextBoldCursor2 = ((iq2) obj).d;
                if (!z && TextUtils.isEmpty(editTextBoldCursor2.getText())) {
                    editTextBoldCursor2.setText("0");
                    return;
                }
                return;
            case 4:
                rb2 rb2Var = (rb2) obj;
                if (z) {
                    rb2Var.L(true);
                    Runnable runnable = rb2Var.k2;
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                rb2Var.K();
                return;
            case 5:
                bp3 bp3Var = (bp3) obj;
                if (z) {
                    bp3Var.c0.b(true);
                    return;
                }
                return;
            case 6:
                ut6 ut6Var = ((fr6) obj).d0;
                if (z) {
                    ut6Var.c.setEditText((EditText) view);
                    ut6Var.c.setDispatchBackWhenEmpty(true);
                    return;
                }
                return;
            case 7:
                l98 l98Var = (l98) obj;
                if (z) {
                    f = 1.0f;
                }
                l98Var.b(f, f, true);
                return;
            case 8:
                l98 l98Var2 = ((nr6) obj).y;
                if (z) {
                    f = 1.0f;
                }
                l98Var2.b(f, f, true);
                return;
            case 9:
                l98 l98Var3 = ((ur6) obj).b;
                if (z) {
                    f = 1.0f;
                }
                l98Var3.b(f, f, true);
                return;
            case 10:
                ut6 ut6Var2 = ((yr6) obj).H;
                if (z) {
                    ut6Var2.c.setEditText((EditText) view);
                    ut6Var2.c.setDispatchBackWhenEmpty(true);
                    return;
                }
                return;
            case 11:
                l98 l98Var4 = ((is6) obj).a;
                if (z) {
                    f = 1.0f;
                }
                l98Var4.b(f, f, true);
                return;
            case 12:
                ut6 ut6Var3 = ((ys6) obj).y0;
                if (z) {
                    ut6Var3.c.setEditText((EditText) view);
                    ut6Var3.c.setDispatchBackWhenEmpty(true);
                    return;
                }
                return;
            case 13:
                l98 l98Var5 = ((tt6) obj).e;
                if (z) {
                    f = 1.0f;
                }
                l98Var5.b(f, f, true);
                return;
            case 14:
                ((hj7) obj).n1.c(z, !TextUtils.isEmpty(hj7Var.o1.getText()));
                return;
            case 15:
                pz7 pz7Var = (pz7) obj;
                if (z && pz7Var.H != null) {
                    pz7Var.Y1(true);
                    pz7Var.H.setCloseButtonVisible(true);
                    if (!pz7Var.H.r.isFocused()) {
                        pz7Var.H.r.requestFocus();
                    }
                    cm.H3(pz7Var.H.r);
                    return;
                }
                return;
            case 16:
                l98 l98Var6 = ((PasscodeActivity) obj).f;
                if (z) {
                    f = 1.0f;
                }
                l98Var6.b(f, f, true);
                return;
            case 17:
                ((g2a) obj).o(z);
                return;
            case 18:
                ((dla) obj).k1.c(z, !TextUtils.isEmpty(dlaVar.l1.getText()));
                return;
            case 19:
                r3c r3cVar = ((o9c) obj).d;
                if (z) {
                    r3cVar.setText(cm.V2(on6.M0(2131743704, null)));
                    return;
                } else {
                    r3cVar.setText(cm.V2(on6.M0(2131743705, null)));
                    return;
                }
            case 20:
                mqc mqcVar = (mqc) obj;
                if (z) {
                    mqcVar.e0.setEditText((EditText) view);
                    mqcVar.e0.setDispatchBackWhenEmpty(true);
                    return;
                }
                return;
            default:
                igd igdVar = (igd) obj;
                if (z) {
                    igdVar.setError(false);
                    igdVar.e();
                    String lowerCase = igdVar.a.getText().toString().trim().toLowerCase();
                    if (lowerCase.isEmpty()) {
                        igdVar.a();
                    } else {
                        igdVar.f(lowerCase);
                    }
                } else {
                    igdVar.a();
                    if (!igdVar.w && !igdVar.b()) {
                        igdVar.setError(true);
                    }
                }
                igdVar.d();
                return;
        }
    }
}
