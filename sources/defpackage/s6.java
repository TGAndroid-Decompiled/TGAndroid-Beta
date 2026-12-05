package defpackage;

import android.text.TextUtils;
import android.view.KeyEvent;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.h0;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class s6 implements TextView.OnEditorActionListener {
    public final byte a;
    public final Object b;

    public s6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        qsa qsaVar;
        ld2 ld2Var;
        qsa qsaVar2;
        sm9 sm9Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                s7 s7Var = (s7) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    pl.v1(s7Var.e);
                    o7 o7Var = s7Var.I;
                    if (o7Var != null) {
                        o7Var.k(s7Var.e);
                    }
                }
                return false;
            case 1:
                ed7 ed7Var = (ed7) obj;
                if (i != 6) {
                    return false;
                }
                ed7Var.run();
                return true;
            case 2:
                zt0 zt0Var = (zt0) obj;
                if (i != 5) {
                    return false;
                }
                zt0Var.z0();
                return true;
            case 3:
                qf1 qf1Var = (qf1) obj;
                if (i != 6 || (qsaVar = qf1Var.c.a) == null) {
                    return false;
                }
                qsaVar.performClick();
                return true;
            case 4:
                bw1 bw1Var = (bw1) obj;
                if (i == 6) {
                    kn8 kn8Var = bw1Var.Kd;
                    if (kn8Var != null && (ld2Var = kn8Var.n) != null) {
                        bw1Var.Ka(ld2Var);
                        return true;
                    }
                } else {
                    bw1Var.getClass();
                }
                return false;
            case 5:
                p52 p52Var = (p52) obj;
                if (i == 6) {
                    b61 b61Var = p52Var.A0;
                    if (b61Var.e0) {
                        b61Var.performClick();
                        return true;
                    }
                }
                return false;
            case 6:
                ua2 ua2Var = (ua2) obj;
                if (i != 6 || (qsaVar2 = ua2Var.a) == null) {
                    return false;
                }
                qsaVar2.performClick();
                return true;
            case 7:
                bi2 bi2Var = (bi2) obj;
                vh2 vh2Var = bi2Var.G;
                if (i != 6) {
                    return false;
                }
                bi2Var.y = false;
                pl.r(vh2Var);
                if (TextUtils.isEmpty(bi2Var.f.getText())) {
                    bi2Var.E = null;
                    bi2Var.d.b();
                    bi2Var.c.g3.O(true);
                } else {
                    pl.e3(vh2Var);
                }
                bi2Var.g0();
                return true;
            case 8:
                ql2 ql2Var = (ql2) obj;
                if (i != 5) {
                    return false;
                }
                ql2Var.a();
                return true;
            case 9:
                cw3 cw3Var = ((dw3) obj).d;
                if (i != 5) {
                    return false;
                }
                cw3Var.requestFocus();
                cw3Var.setSelection(cw3Var.length());
                return true;
            case 10:
                m23 m23Var = (m23) obj;
                if (i != 6) {
                    return false;
                }
                m23Var.run();
                return true;
            case 11:
                ug5 ug5Var = (ug5) obj;
                if (i == 6 && ug5Var.s0()) {
                    return true;
                }
                return false;
            case 12:
                yj6 yj6Var = (yj6) obj;
                if (i != 5) {
                    return false;
                }
                yj6Var.h(null);
                return true;
            case 13:
                fk6 fk6Var = (fk6) obj;
                if (i != 5) {
                    return false;
                }
                fk6Var.h(null);
                return true;
            case 14:
                sk6 sk6Var = (sk6) obj;
                if (i != 5) {
                    return false;
                }
                sk6Var.h(null);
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
                n58 n58Var = (n58) obj;
                if (i != 6) {
                    return false;
                }
                n58Var.n(false);
                return true;
            case 17:
                g78 g78Var = (g78) obj;
                if (i != 5) {
                    return false;
                }
                g78Var.h(null);
                return true;
            case 18:
                h49 h49Var = (h49) obj;
                if (i == 5) {
                    int intValue = ((Integer) textView.getTag()).intValue() + 1;
                    EditTextBoldCursor[] editTextBoldCursorArr = h49Var.a;
                    if (intValue >= editTextBoldCursorArr.length) {
                        return true;
                    }
                    editTextBoldCursorArr[intValue].requestFocus();
                    return true;
                } else if (i != 6) {
                    return false;
                } else {
                    h49Var.finishFragment();
                    return true;
                }
            case 19:
                fj fjVar = (fj) obj;
                if (i != 6) {
                    return false;
                }
                fjVar.h1.a.callOnClick();
                return true;
            case 20:
                tm9 tm9Var = (tm9) obj;
                if (i != 5 || (sm9Var = tm9Var.f2) == null || tm9Var.o2) {
                    return false;
                }
                if (tm9Var.l2) {
                    tm9Var.N();
                    return true;
                }
                sm9Var.P(tm9Var);
                return true;
            case 21:
                wt0 wt0Var = ((t2a) obj).d;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    wt0Var.m();
                    pl.v1(wt0Var);
                }
                return false;
            case 22:
                u8a u8aVar = (u8a) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    pl.v1(u8aVar.T1);
                }
                return false;
            case 23:
                fla flaVar = (fla) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    pl.v1(flaVar.p2.r);
                }
                return false;
            case 24:
                ((nsa) obj).Q(i, keyEvent);
                return false;
            case 25:
                h0 h0Var = (h0) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    pl.v1(h0Var.b);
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
                mjc mjcVar = (mjc) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    pl.v1(mjcVar.L);
                }
                return false;
            case 28:
                h1d h1dVar = (h1d) obj;
                if (i != 3) {
                    return false;
                }
                pl.v1(h1dVar.b);
                return true;
            default:
                x1d x1dVar = (x1d) obj;
                if (i == 6) {
                    b61 b61Var2 = x1dVar.e0;
                    if (b61Var2.e0) {
                        b61Var2.performClick();
                        return true;
                    }
                }
                return false;
        }
    }
}
