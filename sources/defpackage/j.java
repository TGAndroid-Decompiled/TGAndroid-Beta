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
        yna ynaVar;
        ec2 ec2Var;
        yna ynaVar2;
        li9 li9Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) obj;
                if (i != 3) {
                    return false;
                }
                gl.u1(editTextBoldCursor);
                return true;
            case 1:
                r7 r7Var = (r7) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    gl.u1(r7Var.e);
                    n7 n7Var = r7Var.I;
                    if (n7Var != null) {
                        n7Var.k(r7Var.e);
                    }
                }
                return false;
            case 2:
                va7 va7Var = (va7) obj;
                if (i != 6) {
                    return false;
                }
                va7Var.run();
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
                if (i != 6 || (ynaVar = re1Var.c.a) == null) {
                    return false;
                }
                ynaVar.performClick();
                return true;
            case 5:
                cv1 cv1Var = (cv1) obj;
                if (i == 6) {
                    zi8 zi8Var = cv1Var.zd;
                    if (zi8Var != null && (ec2Var = zi8Var.n) != null) {
                        cv1Var.Ka(ec2Var);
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
                m92 m92Var = (m92) obj;
                if (i != 6 || (ynaVar2 = m92Var.a) == null) {
                    return false;
                }
                ynaVar2.performClick();
                return true;
            case 8:
                vg2 vg2Var = (vg2) obj;
                og2 og2Var = vg2Var.G;
                if (i != 6) {
                    return false;
                }
                vg2Var.y = false;
                gl.r(og2Var);
                if (TextUtils.isEmpty(vg2Var.f.getText())) {
                    vg2Var.E = null;
                    vg2Var.d.b();
                    vg2Var.c.g3.O(true);
                } else {
                    gl.d3(og2Var);
                }
                vg2Var.e0();
                return true;
            case 9:
                jk2 jk2Var = (jk2) obj;
                if (i != 5) {
                    return false;
                }
                jk2Var.a();
                return true;
            case 10:
                iu3 iu3Var = ((ju3) obj).d;
                if (i != 5) {
                    return false;
                }
                iu3Var.requestFocus();
                iu3Var.setSelection(iu3Var.length());
                return true;
            case 11:
                z03 z03Var = (z03) obj;
                if (i != 6) {
                    return false;
                }
                z03Var.run();
                return true;
            case 12:
                pd5 pd5Var = (pd5) obj;
                if (i == 6 && pd5Var.q0()) {
                    return true;
                }
                return false;
            case 13:
                qg6 qg6Var = (qg6) obj;
                if (i != 5) {
                    return false;
                }
                qg6Var.h(null);
                return true;
            case 14:
                xg6 xg6Var = (xg6) obj;
                if (i != 5) {
                    return false;
                }
                xg6Var.h(null);
                return true;
            case 15:
                kh6 kh6Var = (kh6) obj;
                if (i != 5) {
                    return false;
                }
                kh6Var.h(null);
                return true;
            case 16:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                boolean z = passcodeActivity.F;
                if (!z) {
                    passcodeActivity.t0();
                    return true;
                } else if (!z) {
                    return false;
                } else {
                    passcodeActivity.s0();
                    return true;
                }
            case 17:
                e18 e18Var = (e18) obj;
                if (i != 6) {
                    return false;
                }
                e18Var.n(false);
                return true;
            case 18:
                v28 v28Var = (v28) obj;
                if (i != 5) {
                    return false;
                }
                v28Var.h(null);
                return true;
            case 19:
                vz8 vz8Var = (vz8) obj;
                if (i == 5) {
                    int intValue = ((Integer) textView.getTag()).intValue() + 1;
                    EditTextBoldCursor[] editTextBoldCursorArr = vz8Var.a;
                    if (intValue >= editTextBoldCursorArr.length) {
                        return true;
                    }
                    editTextBoldCursorArr[intValue].requestFocus();
                    return true;
                } else if (i != 6) {
                    return false;
                } else {
                    vz8Var.finishFragment();
                    return true;
                }
            case 20:
                wi wiVar = (wi) obj;
                if (i != 6) {
                    return false;
                }
                wiVar.l1.a.callOnClick();
                return true;
            case 21:
                mi9 mi9Var = (mi9) obj;
                if (i != 5 || (li9Var = mi9Var.f2) == null || mi9Var.o2) {
                    return false;
                }
                if (mi9Var.l2) {
                    mi9Var.M();
                    return true;
                }
                li9Var.U(mi9Var);
                return true;
            case 22:
                xs0 xs0Var = ((my9) obj).d;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    xs0Var.m();
                    gl.u1(xs0Var);
                }
                return false;
            case 23:
                m4a m4aVar = (m4a) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    gl.u1(m4aVar.X1);
                }
                return false;
            case 24:
                xga xgaVar = (xga) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    gl.u1(xgaVar.t2.r);
                }
                return false;
            case 25:
                ((vna) obj).D(i, keyEvent);
                return false;
            case 26:
                h0 h0Var = (h0) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    gl.u1(h0Var.b);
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
                nec necVar = (nec) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    gl.u1(necVar.L);
                }
                return false;
            default:
                hwc hwcVar = (hwc) obj;
                if (i != 3) {
                    return false;
                }
                gl.u1(hwcVar.b);
                return true;
        }
    }
}
