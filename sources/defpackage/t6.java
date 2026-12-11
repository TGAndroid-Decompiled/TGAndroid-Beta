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
        tta ttaVar;
        td2 td2Var;
        tta ttaVar2;
        on9 on9Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                t7 t7Var = (t7) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    am.w1(t7Var.e);
                    p7 p7Var = t7Var.I;
                    if (p7Var != null) {
                        p7Var.k(t7Var.e);
                    }
                }
                return false;
            case 1:
                bf7 bf7Var = (bf7) obj;
                if (i != 6) {
                    return false;
                }
                bf7Var.run();
                return true;
            case 2:
                ju0 ju0Var = (ju0) obj;
                if (i != 5) {
                    return false;
                }
                ju0Var.A0();
                return true;
            case 3:
                rf1 rf1Var = (rf1) obj;
                if (i != 5) {
                    return false;
                }
                rf1Var.b.d.requestFocus();
                iw3 iw3Var = rf1Var.b.d;
                iw3Var.setSelection(iw3Var.length());
                return true;
            case 4:
                yf1 yf1Var = (yf1) obj;
                if (i != 6 || (ttaVar = yf1Var.c.a) == null) {
                    return false;
                }
                ttaVar.performClick();
                return true;
            case 5:
                hw1 hw1Var = (hw1) obj;
                if (i == 6) {
                    oo8 oo8Var = hw1Var.Od;
                    if (oo8Var != null && (td2Var = oo8Var.n) != null) {
                        hw1Var.La(td2Var);
                        return true;
                    }
                } else {
                    hw1Var.getClass();
                }
                return false;
            case 6:
                u52 u52Var = (u52) obj;
                if (i == 6) {
                    l61 l61Var = u52Var.A0;
                    if (l61Var.e0) {
                        l61Var.performClick();
                        return true;
                    }
                }
                return false;
            case 7:
                cb2 cb2Var = (cb2) obj;
                if (i != 6 || (ttaVar2 = cb2Var.a) == null) {
                    return false;
                }
                ttaVar2.performClick();
                return true;
            case 8:
                ki2 ki2Var = (ki2) obj;
                di2 di2Var = ki2Var.G;
                if (i != 6) {
                    return false;
                }
                ki2Var.y = false;
                am.r(di2Var);
                if (TextUtils.isEmpty(ki2Var.f.getText())) {
                    ki2Var.E = null;
                    ki2Var.d.b();
                    ki2Var.c.h3.O(true);
                } else {
                    am.f3(di2Var);
                }
                ki2Var.h0();
                return true;
            case 9:
                zl2 zl2Var = (zl2) obj;
                if (i != 5) {
                    return false;
                }
                zl2Var.a();
                return true;
            case 10:
                iw3 iw3Var2 = ((jw3) obj).d;
                if (i != 5) {
                    return false;
                }
                iw3Var2.requestFocus();
                iw3Var2.setSelection(iw3Var2.length());
                return true;
            case 11:
                v23 v23Var = (v23) obj;
                if (i != 6) {
                    return false;
                }
                v23Var.run();
                return true;
            case 12:
                q05 q05Var = (q05) obj;
                if (i != 3) {
                    return false;
                }
                q05Var.y = textView.getText().toString();
                q05Var.f();
                q05Var.i(q05Var.y);
                am.w1(textView);
                q05Var.g();
                return true;
            case 13:
                ei5 ei5Var = (ei5) obj;
                if (i == 6 && ei5Var.t0()) {
                    return true;
                }
                return false;
            case 14:
                hl6 hl6Var = (hl6) obj;
                if (i != 5) {
                    return false;
                }
                hl6Var.h(null);
                return true;
            case 15:
                ol6 ol6Var = (ol6) obj;
                if (i != 5) {
                    return false;
                }
                ol6Var.h(null);
                return true;
            case 16:
                cm6 cm6Var = (cm6) obj;
                if (i != 5) {
                    return false;
                }
                cm6Var.h(null);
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
                q68 q68Var = (q68) obj;
                if (i != 6) {
                    return false;
                }
                q68Var.n(false);
                return true;
            case 19:
                i88 i88Var = (i88) obj;
                if (i != 5) {
                    return false;
                }
                i88Var.h(null);
                return true;
            case 20:
                p59 p59Var = (p59) obj;
                if (i == 5) {
                    int intValue = ((Integer) textView.getTag()).intValue() + 1;
                    EditTextBoldCursor[] editTextBoldCursorArr = p59Var.a;
                    if (intValue >= editTextBoldCursorArr.length) {
                        return true;
                    }
                    editTextBoldCursorArr[intValue].requestFocus();
                    return true;
                } else if (i != 6) {
                    return false;
                } else {
                    p59Var.finishFragment();
                    return true;
                }
            case 21:
                qj qjVar = (qj) obj;
                if (i != 6) {
                    return false;
                }
                qjVar.h1.a.callOnClick();
                return true;
            case 22:
                pn9 pn9Var = (pn9) obj;
                if (i != 5 || (on9Var = pn9Var.f2) == null || pn9Var.o2) {
                    return false;
                }
                if (pn9Var.l2) {
                    pn9Var.N();
                    return true;
                }
                on9Var.M(pn9Var);
                return true;
            case 23:
                gu0 gu0Var = ((r3a) obj).d;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    gu0Var.m();
                    am.w1(gu0Var);
                }
                return false;
            case 24:
                s9a s9aVar = (s9a) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    am.w1(s9aVar.T1);
                }
                return false;
            case 25:
                gma gmaVar = (gma) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    am.w1(gmaVar.p2.r);
                }
                return false;
            case 26:
                ((qta) obj).Q(i, keyEvent);
                return false;
            case 27:
                h0 h0Var = (h0) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    am.w1(h0Var.b);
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
                tfc tfcVar = (tfc) obj;
                if (i != 5 && i != 6) {
                    return false;
                }
                tfcVar.D0();
                return true;
        }
    }
}
