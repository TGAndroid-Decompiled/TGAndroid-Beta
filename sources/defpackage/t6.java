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
        dta dtaVar;
        qd2 qd2Var;
        dta dtaVar2;
        dn9 dn9Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                t7 t7Var = (t7) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    ul.v1(t7Var.e);
                    p7 p7Var = t7Var.I;
                    if (p7Var != null) {
                        p7Var.k(t7Var.e);
                    }
                }
                return false;
            case 1:
                ie7 ie7Var = (ie7) obj;
                if (i != 6) {
                    return false;
                }
                ie7Var.run();
                return true;
            case 2:
                eu0 eu0Var = (eu0) obj;
                if (i != 5) {
                    return false;
                }
                eu0Var.z0();
                return true;
            case 3:
                wf1 wf1Var = (wf1) obj;
                if (i != 6 || (dtaVar = wf1Var.c.a) == null) {
                    return false;
                }
                dtaVar.performClick();
                return true;
            case 4:
                gw1 gw1Var = (gw1) obj;
                if (i == 6) {
                    rn8 rn8Var = gw1Var.Kd;
                    if (rn8Var != null && (qd2Var = rn8Var.n) != null) {
                        gw1Var.Ka(qd2Var);
                        return true;
                    }
                } else {
                    gw1Var.getClass();
                }
                return false;
            case 5:
                u52 u52Var = (u52) obj;
                if (i == 6) {
                    g61 g61Var = u52Var.A0;
                    if (g61Var.e0) {
                        g61Var.performClick();
                        return true;
                    }
                }
                return false;
            case 6:
                za2 za2Var = (za2) obj;
                if (i != 6 || (dtaVar2 = za2Var.a) == null) {
                    return false;
                }
                dtaVar2.performClick();
                return true;
            case 7:
                gi2 gi2Var = (gi2) obj;
                ai2 ai2Var = gi2Var.G;
                if (i != 6) {
                    return false;
                }
                gi2Var.y = false;
                ul.r(ai2Var);
                if (TextUtils.isEmpty(gi2Var.f.getText())) {
                    gi2Var.E = null;
                    gi2Var.d.b();
                    gi2Var.c.h3.O(true);
                } else {
                    ul.e3(ai2Var);
                }
                gi2Var.g0();
                return true;
            case 8:
                vl2 vl2Var = (vl2) obj;
                if (i != 5) {
                    return false;
                }
                vl2Var.a();
                return true;
            case 9:
                gw3 gw3Var = ((hw3) obj).d;
                if (i != 5) {
                    return false;
                }
                gw3Var.requestFocus();
                gw3Var.setSelection(gw3Var.length());
                return true;
            case 10:
                r23 r23Var = (r23) obj;
                if (i != 6) {
                    return false;
                }
                r23Var.run();
                return true;
            case 11:
                ah5 ah5Var = (ah5) obj;
                if (i == 6 && ah5Var.s0()) {
                    return true;
                }
                return false;
            case 12:
                dk6 dk6Var = (dk6) obj;
                if (i != 5) {
                    return false;
                }
                dk6Var.h(null);
                return true;
            case 13:
                kk6 kk6Var = (kk6) obj;
                if (i != 5) {
                    return false;
                }
                kk6Var.h(null);
                return true;
            case 14:
                xk6 xk6Var = (xk6) obj;
                if (i != 5) {
                    return false;
                }
                xk6Var.h(null);
                return true;
            case 15:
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
            case 16:
                v58 v58Var = (v58) obj;
                if (i != 6) {
                    return false;
                }
                v58Var.n(false);
                return true;
            case 17:
                n78 n78Var = (n78) obj;
                if (i != 5) {
                    return false;
                }
                n78Var.h(null);
                return true;
            case 18:
                q49 q49Var = (q49) obj;
                if (i == 5) {
                    int intValue = ((Integer) textView.getTag()).intValue() + 1;
                    EditTextBoldCursor[] editTextBoldCursorArr = q49Var.a;
                    if (intValue >= editTextBoldCursorArr.length) {
                        return true;
                    }
                    editTextBoldCursorArr[intValue].requestFocus();
                    return true;
                } else if (i != 6) {
                    return false;
                } else {
                    q49Var.finishFragment();
                    return true;
                }
            case 19:
                lj ljVar = (lj) obj;
                if (i != 6) {
                    return false;
                }
                ljVar.h1.a.callOnClick();
                return true;
            case 20:
                en9 en9Var = (en9) obj;
                if (i != 5 || (dn9Var = en9Var.f2) == null || en9Var.o2) {
                    return false;
                }
                if (en9Var.l2) {
                    en9Var.N();
                    return true;
                }
                dn9Var.P(en9Var);
                return true;
            case 21:
                bu0 bu0Var = ((e3a) obj).d;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    bu0Var.m();
                    ul.v1(bu0Var);
                }
                return false;
            case 22:
                f9a f9aVar = (f9a) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    ul.v1(f9aVar.T1);
                }
                return false;
            case 23:
                qla qlaVar = (qla) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    ul.v1(qlaVar.p2.r);
                }
                return false;
            case 24:
                ((ata) obj).Q(i, keyEvent);
                return false;
            case 25:
                h0 h0Var = (h0) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    ul.v1(h0Var.b);
                }
                return false;
            case 26:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                if (i != 5 && i != 6) {
                    return false;
                }
                twoStepVerificationActivity.y0();
                return true;
            case 27:
                tjc tjcVar = (tjc) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    ul.v1(tjcVar.L);
                }
                return false;
            case 28:
                o1d o1dVar = (o1d) obj;
                if (i != 3) {
                    return false;
                }
                ul.v1(o1dVar.b);
                return true;
            default:
                e2d e2dVar = (e2d) obj;
                if (i == 6) {
                    g61 g61Var2 = e2dVar.e0;
                    if (g61Var2.e0) {
                        g61Var2.performClick();
                        return true;
                    }
                }
                return false;
        }
    }
}
