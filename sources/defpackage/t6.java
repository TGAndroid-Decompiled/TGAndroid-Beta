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
        c3b c3bVar;
        bf2 bf2Var;
        c3b c3bVar2;
        xv9 xv9Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                t7 t7Var = (t7) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    cm.w1(t7Var.e);
                    p7 p7Var = t7Var.L;
                    if (p7Var != null) {
                        p7Var.k(t7Var.e);
                    }
                }
                return false;
            case 1:
                tl7 tl7Var = (tl7) obj;
                if (i != 6) {
                    return false;
                }
                tl7Var.run();
                return true;
            case 2:
                xu0 xu0Var = (xu0) obj;
                if (i != 5) {
                    return false;
                }
                xu0Var.H0();
                return true;
            case 3:
                pg1 pg1Var = (pg1) obj;
                if (i != 5) {
                    return false;
                }
                pg1Var.b.d.requestFocus();
                mz3 mz3Var = pg1Var.b.d;
                mz3Var.setSelection(mz3Var.length());
                return true;
            case 4:
                wg1 wg1Var = (wg1) obj;
                if (i != 6 || (c3bVar = wg1Var.c.a) == null) {
                    return false;
                }
                c3bVar.performClick();
                return true;
            case 5:
                zw1 zw1Var = (zw1) obj;
                if (i == 6) {
                    lw8 lw8Var = zw1Var.Rd;
                    if (lw8Var != null && (bf2Var = lw8Var.n) != null) {
                        zw1Var.Oa(bf2Var);
                        return true;
                    }
                } else {
                    zw1Var.getClass();
                }
                return false;
            case 6:
                w62 w62Var = (w62) obj;
                if (i == 6) {
                    f71 f71Var = w62Var.D0;
                    if (f71Var.h0) {
                        f71Var.performClick();
                        return true;
                    }
                }
                return false;
            case 7:
                ic2 ic2Var = (ic2) obj;
                if (i != 6 || (c3bVar2 = ic2Var.a) == null) {
                    return false;
                }
                c3bVar2.performClick();
                return true;
            case 8:
                zj2 zj2Var = (zj2) obj;
                sj2 sj2Var = zj2Var.J;
                if (i != 6) {
                    return false;
                }
                zj2Var.y = false;
                cm.r(sj2Var);
                if (TextUtils.isEmpty(zj2Var.f.getText())) {
                    zj2Var.H = null;
                    zj2Var.d.b();
                    zj2Var.c.k3.O(true);
                } else {
                    cm.f3(sj2Var);
                }
                zj2Var.n0();
                return true;
            case 9:
                on2 on2Var = (on2) obj;
                if (i != 5) {
                    return false;
                }
                on2Var.a();
                return true;
            case 10:
                mz3 mz3Var2 = ((nz3) obj).d;
                if (i != 5) {
                    return false;
                }
                mz3Var2.requestFocus();
                mz3Var2.setSelection(mz3Var2.length());
                return true;
            case 11:
                n43 n43Var = (n43) obj;
                if (i != 6) {
                    return false;
                }
                n43Var.run();
                return true;
            case 12:
                m55 m55Var = (m55) obj;
                if (i != 3) {
                    return false;
                }
                m55Var.y = textView.getText().toString();
                m55Var.f();
                m55Var.i(m55Var.y);
                cm.w1(textView);
                m55Var.g();
                return true;
            case 13:
                xn5 xn5Var = (xn5) obj;
                if (i == 6 && xn5Var.A0()) {
                    return true;
                }
                return false;
            case 14:
                nr6 nr6Var = (nr6) obj;
                if (i != 5) {
                    return false;
                }
                nr6Var.h(null);
                return true;
            case 15:
                ur6 ur6Var = (ur6) obj;
                if (i != 5) {
                    return false;
                }
                ur6Var.h(null);
                return true;
            case 16:
                is6 is6Var = (is6) obj;
                if (i != 5) {
                    return false;
                }
                is6Var.h(null);
                return true;
            case 17:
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
            case 18:
                me8 me8Var = (me8) obj;
                if (i != 6) {
                    return false;
                }
                me8Var.n(false);
                return true;
            case 19:
                hg8 hg8Var = (hg8) obj;
                if (i != 5) {
                    return false;
                }
                hg8Var.h(null);
                return true;
            case 20:
                od9 od9Var = (od9) obj;
                if (i == 5) {
                    int intValue = ((Integer) textView.getTag()).intValue() + 1;
                    EditTextBoldCursor[] editTextBoldCursorArr = od9Var.a;
                    if (intValue >= editTextBoldCursorArr.length) {
                        return true;
                    }
                    editTextBoldCursorArr[intValue].requestFocus();
                    return true;
                } else if (i != 6) {
                    return false;
                } else {
                    od9Var.finishFragment();
                    return true;
                }
            case 21:
                sj sjVar = (sj) obj;
                if (i != 6) {
                    return false;
                }
                sjVar.k1.a.callOnClick();
                return true;
            case 22:
                yv9 yv9Var = (yv9) obj;
                if (i != 5 || (xv9Var = yv9Var.i2) == null || yv9Var.r2) {
                    return false;
                }
                if (yv9Var.o2) {
                    yv9Var.N();
                    return true;
                }
                xv9Var.F1(yv9Var);
                return true;
            case 23:
                uu0 uu0Var = ((tca) obj).d;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    uu0Var.m();
                    cm.w1(uu0Var);
                }
                return false;
            case 24:
                wia wiaVar = (wia) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    cm.w1(wiaVar.W1);
                }
                return false;
            case 25:
                tva tvaVar = (tva) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    cm.w1(tvaVar.s2.r);
                }
                return false;
            case 26:
                ((z2b) obj).P(i, keyEvent);
                return false;
            case 27:
                i0 i0Var = (i0) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    cm.w1(i0Var.b);
                }
                return false;
            case 28:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                if (i != 5 && i != 6) {
                    return false;
                }
                twoStepVerificationActivity.G0();
                return true;
            default:
                mqc mqcVar = (mqc) obj;
                if (i != 5 && i != 6) {
                    return false;
                }
                mqcVar.K0();
                return true;
        }
    }
}
