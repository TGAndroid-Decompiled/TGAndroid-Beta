package defpackage;

import android.text.TextUtils;
import android.view.KeyEvent;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.i0;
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
        q4b q4bVar;
        wf2 wf2Var;
        q4b q4bVar2;
        hx9 hx9Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                t7 t7Var = (t7) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    an.x1(t7Var.e);
                    p7 p7Var = t7Var.L;
                    if (p7Var != null) {
                        p7Var.k(t7Var.e);
                    }
                }
                return false;
            case 1:
                an.x1(((bd) obj).a);
                return true;
            case 2:
                dm7 dm7Var = (dm7) obj;
                if (i != 6) {
                    return false;
                }
                dm7Var.run();
                return true;
            case 3:
                rv0 rv0Var = (rv0) obj;
                if (i != 5) {
                    return false;
                }
                rv0Var.H0();
                return true;
            case 4:
                ih1 ih1Var = (ih1) obj;
                if (i != 5) {
                    return false;
                }
                ih1Var.b.d.requestFocus();
                p04 p04Var = ih1Var.b.d;
                p04Var.setSelection(p04Var.length());
                return true;
            case 5:
                oh1 oh1Var = (oh1) obj;
                if (i != 6 || (q4bVar = oh1Var.c.a) == null) {
                    return false;
                }
                q4bVar.performClick();
                return true;
            case 6:
                rx1 rx1Var = (rx1) obj;
                if (i == 6) {
                    tx8 tx8Var = rx1Var.Wd;
                    if (tx8Var != null && (wf2Var = tx8Var.n) != null) {
                        rx1Var.Va(wf2Var);
                        return true;
                    }
                } else {
                    rx1Var.getClass();
                }
                return false;
            case 7:
                m72 m72Var = (m72) obj;
                if (i == 6) {
                    z71 z71Var = m72Var.D0;
                    if (z71Var.h0) {
                        z71Var.performClick();
                        return true;
                    }
                }
                return false;
            case 8:
                cd2 cd2Var = (cd2) obj;
                if (i != 6 || (q4bVar2 = cd2Var.a) == null) {
                    return false;
                }
                q4bVar2.performClick();
                return true;
            case 9:
                uk2 uk2Var = (uk2) obj;
                nk2 nk2Var = uk2Var.J;
                if (i != 6) {
                    return false;
                }
                uk2Var.y = false;
                an.r(nk2Var);
                if (TextUtils.isEmpty(uk2Var.f.getText())) {
                    uk2Var.H = null;
                    uk2Var.d.b();
                    uk2Var.c.j3.O(true);
                } else {
                    an.h3(nk2Var);
                }
                uk2Var.o0();
                return true;
            case 10:
                jo2 jo2Var = (jo2) obj;
                if (i != 5) {
                    return false;
                }
                jo2Var.a();
                return true;
            case 11:
                p04 p04Var2 = ((q04) obj).d;
                if (i != 5) {
                    return false;
                }
                p04Var2.requestFocus();
                p04Var2.setSelection(p04Var2.length());
                return true;
            case 12:
                h53 h53Var = (h53) obj;
                if (i != 6) {
                    return false;
                }
                h53Var.run();
                return true;
            case 13:
                n65 n65Var = (n65) obj;
                if (i != 3) {
                    return false;
                }
                n65Var.y = textView.getText().toString();
                n65Var.f();
                n65Var.i(n65Var.y);
                an.x1(textView);
                n65Var.g();
                return true;
            case 14:
                vo5 vo5Var = (vo5) obj;
                if (i == 6 && vo5Var.A0()) {
                    return true;
                }
                return false;
            case 15:
                rs6 rs6Var = (rs6) obj;
                if (i != 5) {
                    return false;
                }
                rs6Var.h(null);
                return true;
            case 16:
                ys6 ys6Var = (ys6) obj;
                if (i != 5) {
                    return false;
                }
                ys6Var.h(null);
                return true;
            case 17:
                mt6 mt6Var = (mt6) obj;
                if (i != 5) {
                    return false;
                }
                mt6Var.h(null);
                return true;
            case 18:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                boolean z = passcodeActivity.I;
                if (!z) {
                    passcodeActivity.D0();
                    return true;
                } else if (!z) {
                    return false;
                } else {
                    passcodeActivity.C0();
                    return true;
                }
            case 19:
                vf8 vf8Var = (vf8) obj;
                if (i != 6) {
                    return false;
                }
                vf8Var.n(false);
                return true;
            case 20:
                nh8 nh8Var = (nh8) obj;
                if (i != 5) {
                    return false;
                }
                nh8Var.h(null);
                return true;
            case 21:
                df9 df9Var = (df9) obj;
                if (i == 5) {
                    int intValue = ((Integer) textView.getTag()).intValue() + 1;
                    EditTextBoldCursor[] editTextBoldCursorArr = df9Var.a;
                    if (intValue >= editTextBoldCursorArr.length) {
                        return true;
                    }
                    editTextBoldCursorArr[intValue].requestFocus();
                    return true;
                } else if (i != 6) {
                    return false;
                } else {
                    df9Var.finishFragment();
                    return true;
                }
            case 22:
                rk rkVar = (rk) obj;
                if (i != 6) {
                    return false;
                }
                rkVar.k1.a.callOnClick();
                return true;
            case 23:
                ix9 ix9Var = (ix9) obj;
                if (i != 5 || (hx9Var = ix9Var.i2) == null || ix9Var.r2) {
                    return false;
                }
                if (ix9Var.o2) {
                    ix9Var.N();
                    return true;
                }
                hx9Var.I1(ix9Var);
                return true;
            case 24:
                ad adVar = ((aea) obj).d;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    adVar.m();
                    an.x1(adVar);
                }
                return false;
            case 25:
                gka gkaVar = (gka) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    an.x1(gkaVar.W1);
                }
                return false;
            case 26:
                bxa bxaVar = (bxa) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    an.x1(bxaVar.s2.r);
                }
                return false;
            case 27:
                ((n4b) obj).R(i, keyEvent);
                return false;
            case 28:
                i0 i0Var = (i0) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    an.x1(i0Var.b);
                }
                return false;
            default:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                if (i != 5 && i != 6) {
                    return false;
                }
                twoStepVerificationActivity.G0();
                return true;
        }
    }
}
