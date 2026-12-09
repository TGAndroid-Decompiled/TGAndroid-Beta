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
        aua auaVar;
        vd2 vd2Var;
        aua auaVar2;
        xn9 xn9Var;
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
                nf7 nf7Var = (nf7) obj;
                if (i != 6) {
                    return false;
                }
                nf7Var.run();
                return true;
            case 2:
                ju0 ju0Var = (ju0) obj;
                if (i != 5) {
                    return false;
                }
                ju0Var.z0();
                return true;
            case 3:
                ag1 ag1Var = (ag1) obj;
                if (i != 6 || (auaVar = ag1Var.c.a) == null) {
                    return false;
                }
                auaVar.performClick();
                return true;
            case 4:
                kw1 kw1Var = (kw1) obj;
                if (i == 6) {
                    yo8 yo8Var = kw1Var.Kd;
                    if (yo8Var != null && (vd2Var = yo8Var.n) != null) {
                        kw1Var.Ka(vd2Var);
                        return true;
                    }
                } else {
                    kw1Var.getClass();
                }
                return false;
            case 5:
                y52 y52Var = (y52) obj;
                if (i == 6) {
                    l61 l61Var = y52Var.A0;
                    if (l61Var.e0) {
                        l61Var.performClick();
                        return true;
                    }
                }
                return false;
            case 6:
                eb2 eb2Var = (eb2) obj;
                if (i != 6 || (auaVar2 = eb2Var.a) == null) {
                    return false;
                }
                auaVar2.performClick();
                return true;
            case 7:
                ki2 ki2Var = (ki2) obj;
                ei2 ei2Var = ki2Var.G;
                if (i != 6) {
                    return false;
                }
                ki2Var.y = false;
                bm.r(ei2Var);
                if (TextUtils.isEmpty(ki2Var.f.getText())) {
                    ki2Var.E = null;
                    ki2Var.d.b();
                    ki2Var.c.h3.O(true);
                } else {
                    bm.f3(ei2Var);
                }
                ki2Var.g0();
                return true;
            case 8:
                zl2 zl2Var = (zl2) obj;
                if (i != 5) {
                    return false;
                }
                zl2Var.a();
                return true;
            case 9:
                kw3 kw3Var = ((lw3) obj).d;
                if (i != 5) {
                    return false;
                }
                kw3Var.requestFocus();
                kw3Var.setSelection(kw3Var.length());
                return true;
            case 10:
                x23 x23Var = (x23) obj;
                if (i != 6) {
                    return false;
                }
                x23Var.run();
                return true;
            case 11:
                q05 q05Var = (q05) obj;
                if (i != 3) {
                    return false;
                }
                q05Var.y = textView.getText().toString();
                q05Var.f();
                q05Var.i(q05Var.y);
                bm.w1(textView);
                q05Var.g();
                return true;
            case 12:
                ei5 ei5Var = (ei5) obj;
                if (i == 6 && ei5Var.s0()) {
                    return true;
                }
                return false;
            case 13:
                il6 il6Var = (il6) obj;
                if (i != 5) {
                    return false;
                }
                il6Var.h(null);
                return true;
            case 14:
                pl6 pl6Var = (pl6) obj;
                if (i != 5) {
                    return false;
                }
                pl6Var.h(null);
                return true;
            case 15:
                dm6 dm6Var = (dm6) obj;
                if (i != 5) {
                    return false;
                }
                dm6Var.h(null);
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
                b78 b78Var = (b78) obj;
                if (i != 6) {
                    return false;
                }
                b78Var.n(false);
                return true;
            case 18:
                s88 s88Var = (s88) obj;
                if (i != 5) {
                    return false;
                }
                s88Var.h(null);
                return true;
            case 19:
                z59 z59Var = (z59) obj;
                if (i == 5) {
                    int intValue = ((Integer) textView.getTag()).intValue() + 1;
                    EditTextBoldCursor[] editTextBoldCursorArr = z59Var.a;
                    if (intValue >= editTextBoldCursorArr.length) {
                        return true;
                    }
                    editTextBoldCursorArr[intValue].requestFocus();
                    return true;
                } else if (i != 6) {
                    return false;
                } else {
                    z59Var.finishFragment();
                    return true;
                }
            case 20:
                rj rjVar = (rj) obj;
                if (i != 6) {
                    return false;
                }
                rjVar.h1.a.callOnClick();
                return true;
            case 21:
                yn9 yn9Var = (yn9) obj;
                if (i != 5 || (xn9Var = yn9Var.f2) == null || yn9Var.o2) {
                    return false;
                }
                if (yn9Var.l2) {
                    yn9Var.N();
                    return true;
                }
                xn9Var.T(yn9Var);
                return true;
            case 22:
                gu0 gu0Var = ((a4a) obj).d;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    gu0Var.m();
                    bm.w1(gu0Var);
                }
                return false;
            case 23:
                aaa aaaVar = (aaa) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    bm.w1(aaaVar.T1);
                }
                return false;
            case 24:
                nma nmaVar = (nma) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    bm.w1(nmaVar.p2.r);
                }
                return false;
            case 25:
                ((xta) obj).Q(i, keyEvent);
                return false;
            case 26:
                h0 h0Var = (h0) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    bm.w1(h0Var.b);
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
                mkc mkcVar = (mkc) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    bm.w1(mkcVar.L);
                }
                return false;
            default:
                i2d i2dVar = (i2d) obj;
                if (i != 3) {
                    return false;
                }
                bm.w1(i2dVar.b);
                return true;
        }
    }
}
