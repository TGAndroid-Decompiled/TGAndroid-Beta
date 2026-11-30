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
        fpa fpaVar;
        fc2 fc2Var;
        fpa fpaVar2;
        sj9 sj9Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) obj;
                if (i != 3) {
                    return false;
                }
                hl.u1(editTextBoldCursor);
                return true;
            case 1:
                r7 r7Var = (r7) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    hl.u1(r7Var.e);
                    n7 n7Var = r7Var.I;
                    if (n7Var != null) {
                        n7Var.k(r7Var.e);
                    }
                }
                return false;
            case 2:
                xb7 xb7Var = (xb7) obj;
                if (i != 6) {
                    return false;
                }
                xb7Var.run();
                return true;
            case 3:
                at0 at0Var = (at0) obj;
                if (i != 5) {
                    return false;
                }
                at0Var.y0();
                return true;
            case 4:
                re1 re1Var = (re1) obj;
                if (i != 6 || (fpaVar = re1Var.c.a) == null) {
                    return false;
                }
                fpaVar.performClick();
                return true;
            case 5:
                cv1 cv1Var = (cv1) obj;
                if (i == 6) {
                    ik8 ik8Var = cv1Var.Cd;
                    if (ik8Var != null && (fc2Var = ik8Var.n) != null) {
                        cv1Var.Ja(fc2Var);
                        return true;
                    }
                } else {
                    cv1Var.getClass();
                }
                return false;
            case 6:
                m42 m42Var = (m42) obj;
                if (i == 6) {
                    d51 d51Var = m42Var.p0;
                    if (d51Var.e0) {
                        d51Var.performClick();
                        return true;
                    }
                }
                return false;
            case 7:
                n92 n92Var = (n92) obj;
                if (i != 6 || (fpaVar2 = n92Var.a) == null) {
                    return false;
                }
                fpaVar2.performClick();
                return true;
            case 8:
                wg2 wg2Var = (wg2) obj;
                pg2 pg2Var = wg2Var.G;
                if (i != 6) {
                    return false;
                }
                wg2Var.y = false;
                hl.r(pg2Var);
                if (TextUtils.isEmpty(wg2Var.f.getText())) {
                    wg2Var.E = null;
                    wg2Var.d.b();
                    wg2Var.c.g3.O(true);
                } else {
                    hl.d3(pg2Var);
                }
                wg2Var.f0();
                return true;
            case 9:
                kk2 kk2Var = (kk2) obj;
                if (i != 5) {
                    return false;
                }
                kk2Var.a();
                return true;
            case 10:
                mu3 mu3Var = ((nu3) obj).d;
                if (i != 5) {
                    return false;
                }
                mu3Var.requestFocus();
                mu3Var.setSelection(mu3Var.length());
                return true;
            case 11:
                a13 a13Var = (a13) obj;
                if (i != 6) {
                    return false;
                }
                a13Var.run();
                return true;
            case 12:
                te5 te5Var = (te5) obj;
                if (i == 6 && te5Var.r0()) {
                    return true;
                }
                return false;
            case 13:
                vh6 vh6Var = (vh6) obj;
                if (i != 5) {
                    return false;
                }
                vh6Var.h(null);
                return true;
            case 14:
                ci6 ci6Var = (ci6) obj;
                if (i != 5) {
                    return false;
                }
                ci6Var.h(null);
                return true;
            case 15:
                pi6 pi6Var = (pi6) obj;
                if (i != 5) {
                    return false;
                }
                pi6Var.h(null);
                return true;
            case 16:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                boolean z = passcodeActivity.F;
                if (!z) {
                    passcodeActivity.u0();
                    return true;
                } else if (!z) {
                    return false;
                } else {
                    passcodeActivity.t0();
                    return true;
                }
            case 17:
                k28 k28Var = (k28) obj;
                if (i != 6) {
                    return false;
                }
                k28Var.n(false);
                return true;
            case 18:
                c48 c48Var = (c48) obj;
                if (i != 5) {
                    return false;
                }
                c48Var.h(null);
                return true;
            case 19:
                e19 e19Var = (e19) obj;
                if (i == 5) {
                    int intValue = ((Integer) textView.getTag()).intValue() + 1;
                    EditTextBoldCursor[] editTextBoldCursorArr = e19Var.a;
                    if (intValue >= editTextBoldCursorArr.length) {
                        return true;
                    }
                    editTextBoldCursorArr[intValue].requestFocus();
                    return true;
                } else if (i != 6) {
                    return false;
                } else {
                    e19Var.finishFragment();
                    return true;
                }
            case 20:
                xi xiVar = (xi) obj;
                if (i != 6) {
                    return false;
                }
                xiVar.l1.a.callOnClick();
                return true;
            case 21:
                tj9 tj9Var = (tj9) obj;
                if (i != 5 || (sj9Var = tj9Var.f2) == null || tj9Var.o2) {
                    return false;
                }
                if (tj9Var.l2) {
                    tj9Var.M();
                    return true;
                }
                sj9Var.Q(tj9Var);
                return true;
            case 22:
                xs0 xs0Var = ((tz9) obj).d;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    xs0Var.m();
                    hl.u1(xs0Var);
                }
                return false;
            case 23:
                u5a u5aVar = (u5a) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    hl.u1(u5aVar.X1);
                }
                return false;
            case 24:
                dia diaVar = (dia) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    hl.u1(diaVar.t2.r);
                }
                return false;
            case 25:
                ((cpa) obj).D(i, keyEvent);
                return false;
            case 26:
                h0 h0Var = (h0) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    hl.u1(h0Var.b);
                }
                return false;
            case 27:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                if (i != 5 && i != 6) {
                    return false;
                }
                twoStepVerificationActivity.x0();
                return true;
            case 28:
                ufc ufcVar = (ufc) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    hl.u1(ufcVar.L);
                }
                return false;
            default:
                sxc sxcVar = (sxc) obj;
                if (i != 3) {
                    return false;
                }
                hl.u1(sxcVar.b);
                return true;
        }
    }
}
