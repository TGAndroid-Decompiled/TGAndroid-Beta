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
        hva hvaVar;
        yd2 yd2Var;
        hva hvaVar2;
        ap9 ap9Var;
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
                eg7 eg7Var = (eg7) obj;
                if (i != 6) {
                    return false;
                }
                eg7Var.run();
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
                if (i != 6 || (hvaVar = cg1Var.c.a) == null) {
                    return false;
                }
                hvaVar.performClick();
                return true;
            case 5:
                gw1 gw1Var = (gw1) obj;
                if (i == 6) {
                    up8 up8Var = gw1Var.Nd;
                    if (up8Var != null && (yd2Var = up8Var.n) != null) {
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
                if (i != 6 || (hvaVar2 = fb2Var.a) == null) {
                    return false;
                }
                hvaVar2.performClick();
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
                l15 l15Var = (l15) obj;
                if (i != 3) {
                    return false;
                }
                l15Var.y = textView.getText().toString();
                l15Var.f();
                l15Var.i(l15Var.y);
                bm.w1(textView);
                l15Var.g();
                return true;
            case 13:
                ej5 ej5Var = (ej5) obj;
                if (i == 6 && ej5Var.t0()) {
                    return true;
                }
                return false;
            case 14:
                im6 im6Var = (im6) obj;
                if (i != 5) {
                    return false;
                }
                im6Var.h(null);
                return true;
            case 15:
                pm6 pm6Var = (pm6) obj;
                if (i != 5) {
                    return false;
                }
                pm6Var.h(null);
                return true;
            case 16:
                dn6 dn6Var = (dn6) obj;
                if (i != 5) {
                    return false;
                }
                dn6Var.h(null);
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
                w78 w78Var = (w78) obj;
                if (i != 6) {
                    return false;
                }
                w78Var.n(false);
                return true;
            case 19:
                q98 q98Var = (q98) obj;
                if (i != 5) {
                    return false;
                }
                q98Var.h(null);
                return true;
            case 20:
                w69 w69Var = (w69) obj;
                if (i == 5) {
                    int intValue = ((Integer) textView.getTag()).intValue() + 1;
                    EditTextBoldCursor[] editTextBoldCursorArr = w69Var.a;
                    if (intValue >= editTextBoldCursorArr.length) {
                        return true;
                    }
                    editTextBoldCursorArr[intValue].requestFocus();
                    return true;
                } else if (i != 6) {
                    return false;
                } else {
                    w69Var.finishFragment();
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
                bp9 bp9Var = (bp9) obj;
                if (i != 5 || (ap9Var = bp9Var.f2) == null || bp9Var.o2) {
                    return false;
                }
                if (bp9Var.l2) {
                    bp9Var.N();
                    return true;
                }
                ap9Var.F1(bp9Var);
                return true;
            case 23:
                gu0 gu0Var = ((c5a) obj).d;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    gu0Var.m();
                    bm.w1(gu0Var);
                }
                return false;
            case 24:
                dba dbaVar = (dba) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    bm.w1(dbaVar.T1);
                }
                return false;
            case 25:
                wna wnaVar = (wna) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    bm.w1(wnaVar.p2.r);
                }
                return false;
            case 26:
                ((eva) obj).Q(i, keyEvent);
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
                xhc xhcVar = (xhc) obj;
                if (i != 5 && i != 6) {
                    return false;
                }
                xhcVar.D0();
                return true;
        }
    }
}
