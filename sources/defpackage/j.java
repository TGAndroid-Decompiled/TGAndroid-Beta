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
        dra draVar;
        ld2 ld2Var;
        dra draVar2;
        ll9 ll9Var;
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
                qd7 qd7Var = (qd7) obj;
                if (i != 6) {
                    return false;
                }
                qd7Var.run();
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
                if (i != 6 || (draVar = qf1Var.c.a) == null) {
                    return false;
                }
                draVar.performClick();
                return true;
            case 5:
                bw1 bw1Var = (bw1) obj;
                if (i == 6) {
                    cm8 cm8Var = bw1Var.Cd;
                    if (cm8Var != null && (ld2Var = cm8Var.n) != null) {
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
                if (i != 6 || (draVar2 = ua2Var.a) == null) {
                    return false;
                }
                draVar2.performClick();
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
                lg5 lg5Var = (lg5) obj;
                if (i == 6 && lg5Var.s0()) {
                    return true;
                }
                return false;
            case 13:
                mj6 mj6Var = (mj6) obj;
                if (i != 5) {
                    return false;
                }
                mj6Var.h(null);
                return true;
            case 14:
                tj6 tj6Var = (tj6) obj;
                if (i != 5) {
                    return false;
                }
                tj6Var.h(null);
                return true;
            case 15:
                gk6 gk6Var = (gk6) obj;
                if (i != 5) {
                    return false;
                }
                gk6Var.h(null);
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
                d48 d48Var = (d48) obj;
                if (i != 6) {
                    return false;
                }
                d48Var.n(false);
                return true;
            case 18:
                w58 w58Var = (w58) obj;
                if (i != 5) {
                    return false;
                }
                w58Var.h(null);
                return true;
            case 19:
                y29 y29Var = (y29) obj;
                if (i == 5) {
                    int intValue = ((Integer) textView.getTag()).intValue() + 1;
                    EditTextBoldCursor[] editTextBoldCursorArr = y29Var.a;
                    if (intValue >= editTextBoldCursorArr.length) {
                        return true;
                    }
                    editTextBoldCursorArr[intValue].requestFocus();
                    return true;
                } else if (i != 6) {
                    return false;
                } else {
                    y29Var.finishFragment();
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
                ml9 ml9Var = (ml9) obj;
                if (i != 5 || (ll9Var = ml9Var.f2) == null || ml9Var.o2) {
                    return false;
                }
                if (ml9Var.l2) {
                    ml9Var.N();
                    return true;
                }
                ll9Var.P(ml9Var);
                return true;
            case 22:
                vt0 vt0Var = ((m1a) obj).d;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    vt0Var.m();
                    ol.u1(vt0Var);
                }
                return false;
            case 23:
                m7a m7aVar = (m7a) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    ol.u1(m7aVar.T1);
                }
                return false;
            case 24:
                yja yjaVar = (yja) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    ol.u1(yjaVar.p2.r);
                }
                return false;
            case 25:
                ((ara) obj).R(i, keyEvent);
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
                whc whcVar = (whc) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    ol.u1(whcVar.L);
                }
                return false;
            default:
                szc szcVar = (szc) obj;
                if (i != 3) {
                    return false;
                }
                ol.u1(szcVar.b);
                return true;
        }
    }
}
