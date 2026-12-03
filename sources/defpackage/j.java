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
        md2 md2Var;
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
                pl.v1(editTextBoldCursor);
                return true;
            case 1:
                r7 r7Var = (r7) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    pl.v1(r7Var.e);
                    n7 n7Var = r7Var.I;
                    if (n7Var != null) {
                        n7Var.k(r7Var.e);
                    }
                }
                return false;
            case 2:
                dd7 dd7Var = (dd7) obj;
                if (i != 6) {
                    return false;
                }
                dd7Var.run();
                return true;
            case 3:
                zt0 zt0Var = (zt0) obj;
                if (i != 5) {
                    return false;
                }
                zt0Var.z0();
                return true;
            case 4:
                rf1 rf1Var = (rf1) obj;
                if (i != 6 || (eraVar = rf1Var.c.a) == null) {
                    return false;
                }
                eraVar.performClick();
                return true;
            case 5:
                cw1 cw1Var = (cw1) obj;
                if (i == 6) {
                    dm8 dm8Var = cw1Var.Fd;
                    if (dm8Var != null && (md2Var = dm8Var.n) != null) {
                        cw1Var.Ka(md2Var);
                        return true;
                    }
                } else {
                    cw1Var.getClass();
                }
                return false;
            case 6:
                q52 q52Var = (q52) obj;
                if (i == 6) {
                    b61 b61Var = q52Var.A0;
                    if (b61Var.e0) {
                        b61Var.performClick();
                        return true;
                    }
                }
                return false;
            case 7:
                va2 va2Var = (va2) obj;
                if (i != 6 || (eraVar2 = va2Var.a) == null) {
                    return false;
                }
                eraVar2.performClick();
                return true;
            case 8:
                ci2 ci2Var = (ci2) obj;
                wh2 wh2Var = ci2Var.G;
                if (i != 6) {
                    return false;
                }
                ci2Var.y = false;
                pl.r(wh2Var);
                if (TextUtils.isEmpty(ci2Var.f.getText())) {
                    ci2Var.E = null;
                    ci2Var.d.b();
                    ci2Var.c.g3.O(true);
                } else {
                    pl.e3(wh2Var);
                }
                ci2Var.g0();
                return true;
            case 9:
                rl2 rl2Var = (rl2) obj;
                if (i != 5) {
                    return false;
                }
                rl2Var.a();
                return true;
            case 10:
                bw3 bw3Var = ((cw3) obj).d;
                if (i != 5) {
                    return false;
                }
                bw3Var.requestFocus();
                bw3Var.setSelection(bw3Var.length());
                return true;
            case 11:
                n23 n23Var = (n23) obj;
                if (i != 6) {
                    return false;
                }
                n23Var.run();
                return true;
            case 12:
                ng5 ng5Var = (ng5) obj;
                if (i == 6 && ng5Var.s0()) {
                    return true;
                }
                return false;
            case 13:
                oj6 oj6Var = (oj6) obj;
                if (i != 5) {
                    return false;
                }
                oj6Var.h(null);
                return true;
            case 14:
                vj6 vj6Var = (vj6) obj;
                if (i != 5) {
                    return false;
                }
                vj6Var.h(null);
                return true;
            case 15:
                ik6 ik6Var = (ik6) obj;
                if (i != 5) {
                    return false;
                }
                ik6Var.h(null);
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
                fj fjVar = (fj) obj;
                if (i != 6) {
                    return false;
                }
                fjVar.h1.a.callOnClick();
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
                wt0 wt0Var = ((n1a) obj).d;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    wt0Var.m();
                    pl.v1(wt0Var);
                }
                return false;
            case 23:
                n7a n7aVar = (n7a) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    pl.v1(n7aVar.T1);
                }
                return false;
            case 24:
                zja zjaVar = (zja) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    pl.v1(zjaVar.p2.r);
                }
                return false;
            case 25:
                ((bra) obj).Q(i, keyEvent);
                return false;
            case 26:
                h0 h0Var = (h0) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    pl.v1(h0Var.b);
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
                    pl.v1(xhcVar.L);
                }
                return false;
            default:
                tzc tzcVar = (tzc) obj;
                if (i != 3) {
                    return false;
                }
                pl.v1(tzcVar.b);
                return true;
        }
    }
}
