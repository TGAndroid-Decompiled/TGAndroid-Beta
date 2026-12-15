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
        fva fvaVar;
        yd2 yd2Var;
        fva fvaVar2;
        yo9 yo9Var;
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
                cg7 cg7Var = (cg7) obj;
                if (i != 6) {
                    return false;
                }
                cg7Var.run();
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
                zw3 zw3Var = vf1Var.b.d;
                zw3Var.setSelection(zw3Var.length());
                return true;
            case 4:
                cg1 cg1Var = (cg1) obj;
                if (i != 6 || (fvaVar = cg1Var.c.a) == null) {
                    return false;
                }
                fvaVar.performClick();
                return true;
            case 5:
                gw1 gw1Var = (gw1) obj;
                if (i == 6) {
                    sp8 sp8Var = gw1Var.Nd;
                    if (sp8Var != null && (yd2Var = sp8Var.n) != null) {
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
                if (i != 6 || (fvaVar2 = fb2Var.a) == null) {
                    return false;
                }
                fvaVar2.performClick();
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
                zw3 zw3Var2 = ((ax3) obj).d;
                if (i != 5) {
                    return false;
                }
                zw3Var2.requestFocus();
                zw3Var2.setSelection(zw3Var2.length());
                return true;
            case 11:
                i33 i33Var = (i33) obj;
                if (i != 6) {
                    return false;
                }
                i33Var.run();
                return true;
            case 12:
                j15 j15Var = (j15) obj;
                if (i != 3) {
                    return false;
                }
                j15Var.y = textView.getText().toString();
                j15Var.f();
                j15Var.i(j15Var.y);
                bm.w1(textView);
                j15Var.g();
                return true;
            case 13:
                cj5 cj5Var = (cj5) obj;
                if (i == 6 && cj5Var.t0()) {
                    return true;
                }
                return false;
            case 14:
                gm6 gm6Var = (gm6) obj;
                if (i != 5) {
                    return false;
                }
                gm6Var.h(null);
                return true;
            case 15:
                nm6 nm6Var = (nm6) obj;
                if (i != 5) {
                    return false;
                }
                nm6Var.h(null);
                return true;
            case 16:
                bn6 bn6Var = (bn6) obj;
                if (i != 5) {
                    return false;
                }
                bn6Var.h(null);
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
                u78 u78Var = (u78) obj;
                if (i != 6) {
                    return false;
                }
                u78Var.n(false);
                return true;
            case 19:
                o98 o98Var = (o98) obj;
                if (i != 5) {
                    return false;
                }
                o98Var.h(null);
                return true;
            case 20:
                u69 u69Var = (u69) obj;
                if (i == 5) {
                    int intValue = ((Integer) textView.getTag()).intValue() + 1;
                    EditTextBoldCursor[] editTextBoldCursorArr = u69Var.a;
                    if (intValue >= editTextBoldCursorArr.length) {
                        return true;
                    }
                    editTextBoldCursorArr[intValue].requestFocus();
                    return true;
                } else if (i != 6) {
                    return false;
                } else {
                    u69Var.finishFragment();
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
                zo9 zo9Var = (zo9) obj;
                if (i != 5 || (yo9Var = zo9Var.f2) == null || zo9Var.o2) {
                    return false;
                }
                if (zo9Var.l2) {
                    zo9Var.N();
                    return true;
                }
                yo9Var.F1(zo9Var);
                return true;
            case 23:
                gu0 gu0Var = ((a5a) obj).d;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    gu0Var.m();
                    bm.w1(gu0Var);
                }
                return false;
            case 24:
                bba bbaVar = (bba) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    bm.w1(bbaVar.T1);
                }
                return false;
            case 25:
                una unaVar = (una) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    bm.w1(unaVar.p2.r);
                }
                return false;
            case 26:
                ((cva) obj).Q(i, keyEvent);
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
                vhc vhcVar = (vhc) obj;
                if (i != 5 && i != 6) {
                    return false;
                }
                vhcVar.D0();
                return true;
        }
    }
}
