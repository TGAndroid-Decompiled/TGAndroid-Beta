package defpackage;

import android.text.TextUtils;
import android.view.KeyEvent;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.h0;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class j implements TextView.OnEditorActionListener {
    public final byte a;
    public final Object b;

    public j(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        era eraVar;
        ld2 ld2Var;
        era eraVar2;
        ml9 ml9Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) obj;
                if (i != 3) {
                    return false;
                }
                ol.u1(editTextBoldCursor);
                return true;
            case 1:
                r7 r7Var = (r7) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    ol.u1(r7Var.e);
                    n7 n7Var = r7Var.I;
                    if (n7Var != null) {
                        n7Var.k(r7Var.e);
                    }
                }
                return false;
            case 2:
                rd7 rd7Var = (rd7) obj;
                if (i != 6) {
                    return false;
                }
                rd7Var.run();
                return true;
            case 3:
                yt0 yt0Var = (yt0) obj;
                if (i != 5) {
                    return false;
                }
                yt0Var.z0();
                return true;
            case 4:
                qf1 qf1Var = (qf1) obj;
                if (i != 6 || (eraVar = qf1Var.c.a) == null) {
                    return false;
                }
                eraVar.performClick();
                return true;
            case 5:
                bw1 bw1Var = (bw1) obj;
                if (i == 6) {
                    dm8 dm8Var = bw1Var.Cd;
                    if (dm8Var != null && (ld2Var = dm8Var.n) != null) {
                        bw1Var.Ka(ld2Var);
                        return true;
                    }
                } else {
                    bw1Var.getClass();
                }
                return false;
            case 6:
                p52 p52Var = (p52) obj;
                if (i == 6) {
                    a61 a61Var = p52Var.A0;
                    if (a61Var.e0) {
                        a61Var.performClick();
                        return true;
                    }
                }
                return false;
            case 7:
                ua2 ua2Var = (ua2) obj;
                if (i != 6 || (eraVar2 = ua2Var.a) == null) {
                    return false;
                }
                eraVar2.performClick();
                return true;
            case 8:
                bi2 bi2Var = (bi2) obj;
                vh2 vh2Var = bi2Var.G;
                if (i != 6) {
                    return false;
                }
                bi2Var.y = false;
                ol.r(vh2Var);
                if (TextUtils.isEmpty(bi2Var.f.getText())) {
                    bi2Var.E = null;
                    bi2Var.d.b();
                    bi2Var.c.g3.O(true);
                } else {
                    ol.d3(vh2Var);
                }
                bi2Var.g0();
                return true;
            case 9:
                ql2 ql2Var = (ql2) obj;
                if (i != 5) {
                    return false;
                }
                ql2Var.a();
                return true;
            case 10:
                aw3 aw3Var = ((bw3) obj).d;
                if (i != 5) {
                    return false;
                }
                aw3Var.requestFocus();
                aw3Var.setSelection(aw3Var.length());
                return true;
            case 11:
                m23 m23Var = (m23) obj;
                if (i != 6) {
                    return false;
                }
                m23Var.run();
                return true;
            case 12:
                mg5 mg5Var = (mg5) obj;
                if (i == 6 && mg5Var.s0()) {
                    return true;
                }
                return false;
            case 13:
                nj6 nj6Var = (nj6) obj;
                if (i != 5) {
                    return false;
                }
                nj6Var.h(null);
                return true;
            case 14:
                uj6 uj6Var = (uj6) obj;
                if (i != 5) {
                    return false;
                }
                uj6Var.h(null);
                return true;
            case 15:
                hk6 hk6Var = (hk6) obj;
                if (i != 5) {
                    return false;
                }
                hk6Var.h(null);
                return true;
            case 16:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                boolean z = passcodeActivity.F;
                if (!z) {
                    passcodeActivity.v0();
                    return true;
                } else if (!z) {
                    return false;
                } else {
                    passcodeActivity.u0();
                    return true;
                }
            case 17:
                e48 e48Var = (e48) obj;
                if (i != 6) {
                    return false;
                }
                e48Var.n(false);
                return true;
            case 18:
                x58 x58Var = (x58) obj;
                if (i != 5) {
                    return false;
                }
                x58Var.h(null);
                return true;
            case 19:
                z29 z29Var = (z29) obj;
                if (i == 5) {
                    int intValue = ((Integer) textView.getTag()).intValue() + 1;
                    EditTextBoldCursor[] editTextBoldCursorArr = z29Var.a;
                    if (intValue >= editTextBoldCursorArr.length) {
                        return true;
                    }
                    editTextBoldCursorArr[intValue].requestFocus();
                    return true;
                } else if (i != 6) {
                    return false;
                } else {
                    z29Var.finishFragment();
                    return true;
                }
            case 20:
                ej ejVar = (ej) obj;
                if (i != 6) {
                    return false;
                }
                ejVar.h1.a.callOnClick();
                return true;
            case 21:
                nl9 nl9Var = (nl9) obj;
                if (i != 5 || (ml9Var = nl9Var.f2) == null || nl9Var.o2) {
                    return false;
                }
                if (nl9Var.l2) {
                    nl9Var.N();
                    return true;
                }
                ml9Var.P(nl9Var);
                return true;
            case 22:
                vt0 vt0Var = ((n1a) obj).d;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    vt0Var.m();
                    ol.u1(vt0Var);
                }
                return false;
            case 23:
                n7a n7aVar = (n7a) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    ol.u1(n7aVar.T1);
                }
                return false;
            case 24:
                zja zjaVar = (zja) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    ol.u1(zjaVar.p2.r);
                }
                return false;
            case 25:
                ((bra) obj).R(i, keyEvent);
                return false;
            case 26:
                h0 h0Var = (h0) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    ol.u1(h0Var.b);
                }
                return false;
            case 27:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                if (i != 5 && i != 6) {
                    return false;
                }
                twoStepVerificationActivity.y0();
                return true;
            case 28:
                xhc xhcVar = (xhc) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    ol.u1(xhcVar.L);
                }
                return false;
            default:
                tzc tzcVar = (tzc) obj;
                if (i != 3) {
                    return false;
                }
                ol.u1(tzcVar.b);
                return true;
        }
    }
}
