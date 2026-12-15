package defpackage;

import android.text.TextUtils;
import android.view.KeyEvent;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.h0;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class t6 implements TextView.OnEditorActionListener {
    public final byte a;
    public final Object b;

    public t6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        eva evaVar;
        yd2 yd2Var;
        eva evaVar2;
        xo9 xo9Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                t7 t7Var = (t7) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    bm.w1(t7Var.e);
                    p7 p7Var = t7Var.I;
                    if (p7Var != null) {
                        p7Var.k(t7Var.e);
                    }
                }
                return false;
            case 1:
                bg7 bg7Var = (bg7) obj;
                if (i != 6) {
                    return false;
                }
                bg7Var.run();
                return true;
            case 2:
                ju0 ju0Var = (ju0) obj;
                if (i != 5) {
                    return false;
                }
                ju0Var.A0();
                return true;
            case 3:
                vf1 vf1Var = (vf1) obj;
                if (i != 5) {
                    return false;
                }
                vf1Var.b.d.requestFocus();
                yw3 yw3Var = vf1Var.b.d;
                yw3Var.setSelection(yw3Var.length());
                return true;
            case 4:
                cg1 cg1Var = (cg1) obj;
                if (i != 6 || (evaVar = cg1Var.c.a) == null) {
                    return false;
                }
                evaVar.performClick();
                return true;
            case 5:
                gw1 gw1Var = (gw1) obj;
                if (i == 6) {
                    rp8 rp8Var = gw1Var.Nd;
                    if (rp8Var != null && (yd2Var = rp8Var.n) != null) {
                        gw1Var.Ha(yd2Var);
                        return true;
                    }
                } else {
                    gw1Var.getClass();
                }
                return false;
            case 6:
                u52 u52Var = (u52) obj;
                if (i == 6) {
                    o61 o61Var = u52Var.A0;
                    if (o61Var.e0) {
                        o61Var.performClick();
                        return true;
                    }
                }
                return false;
            case 7:
                fb2 fb2Var = (fb2) obj;
                if (i != 6 || (evaVar2 = fb2Var.a) == null) {
                    return false;
                }
                evaVar2.performClick();
                return true;
            case 8:
                wi2 wi2Var = (wi2) obj;
                pi2 pi2Var = wi2Var.G;
                if (i != 6) {
                    return false;
                }
                wi2Var.y = false;
                bm.r(pi2Var);
                if (TextUtils.isEmpty(wi2Var.f.getText())) {
                    wi2Var.E = null;
                    wi2Var.d.b();
                    wi2Var.c.h3.O(true);
                } else {
                    bm.f3(pi2Var);
                }
                wi2Var.h0();
                return true;
            case 9:
                lm2 lm2Var = (lm2) obj;
                if (i != 5) {
                    return false;
                }
                lm2Var.a();
                return true;
            case 10:
                yw3 yw3Var2 = ((zw3) obj).d;
                if (i != 5) {
                    return false;
                }
                yw3Var2.requestFocus();
                yw3Var2.setSelection(yw3Var2.length());
                return true;
            case 11:
                i33 i33Var = (i33) obj;
                if (i != 6) {
                    return false;
                }
                i33Var.run();
                return true;
            case 12:
                i15 i15Var = (i15) obj;
                if (i != 3) {
                    return false;
                }
                i15Var.y = textView.getText().toString();
                i15Var.f();
                i15Var.i(i15Var.y);
                bm.w1(textView);
                i15Var.g();
                return true;
            case 13:
                bj5 bj5Var = (bj5) obj;
                if (i == 6 && bj5Var.t0()) {
                    return true;
                }
                return false;
            case 14:
                fm6 fm6Var = (fm6) obj;
                if (i != 5) {
                    return false;
                }
                fm6Var.h(null);
                return true;
            case 15:
                mm6 mm6Var = (mm6) obj;
                if (i != 5) {
                    return false;
                }
                mm6Var.h(null);
                return true;
            case 16:
                an6 an6Var = (an6) obj;
                if (i != 5) {
                    return false;
                }
                an6Var.h(null);
                return true;
            case 17:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                boolean z = passcodeActivity.F;
                if (!z) {
                    passcodeActivity.w0();
                    return true;
                } else if (!z) {
                    return false;
                } else {
                    passcodeActivity.v0();
                    return true;
                }
            case 18:
                t78 t78Var = (t78) obj;
                if (i != 6) {
                    return false;
                }
                t78Var.n(false);
                return true;
            case 19:
                n98 n98Var = (n98) obj;
                if (i != 5) {
                    return false;
                }
                n98Var.h(null);
                return true;
            case 20:
                t69 t69Var = (t69) obj;
                if (i == 5) {
                    int intValue = ((Integer) textView.getTag()).intValue() + 1;
                    EditTextBoldCursor[] editTextBoldCursorArr = t69Var.a;
                    if (intValue >= editTextBoldCursorArr.length) {
                        return true;
                    }
                    editTextBoldCursorArr[intValue].requestFocus();
                    return true;
                } else if (i != 6) {
                    return false;
                } else {
                    t69Var.finishFragment();
                    return true;
                }
            case 21:
                rj rjVar = (rj) obj;
                if (i != 6) {
                    return false;
                }
                rjVar.h1.a.callOnClick();
                return true;
            case 22:
                yo9 yo9Var = (yo9) obj;
                if (i != 5 || (xo9Var = yo9Var.f2) == null || yo9Var.o2) {
                    return false;
                }
                if (yo9Var.l2) {
                    yo9Var.N();
                    return true;
                }
                xo9Var.F1(yo9Var);
                return true;
            case 23:
                gu0 gu0Var = ((z4a) obj).d;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    gu0Var.m();
                    bm.w1(gu0Var);
                }
                return false;
            case 24:
                aba abaVar = (aba) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    bm.w1(abaVar.T1);
                }
                return false;
            case 25:
                tna tnaVar = (tna) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    bm.w1(tnaVar.p2.r);
                }
                return false;
            case 26:
                ((bva) obj).Q(i, keyEvent);
                return false;
            case 27:
                h0 h0Var = (h0) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    bm.w1(h0Var.b);
                }
                return false;
            case 28:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                if (i != 5 && i != 6) {
                    return false;
                }
                twoStepVerificationActivity.z0();
                return true;
            default:
                thc thcVar = (thc) obj;
                if (i != 5 && i != 6) {
                    return false;
                }
                thcVar.D0();
                return true;
        }
    }
}
