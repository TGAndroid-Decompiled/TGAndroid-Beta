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
        y4b y4bVar;
        eg2 eg2Var;
        y4b y4bVar2;
        ox9 ox9Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                t7 t7Var = (t7) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    cn.x1(t7Var.e);
                    p7 p7Var = t7Var.L;
                    if (p7Var != null) {
                        p7Var.k(t7Var.e);
                    }
                }
                return false;
            case 1:
                cn.x1(((bd) obj).a);
                return true;
            case 2:
                om7 om7Var = (om7) obj;
                if (i != 6) {
                    return false;
                }
                om7Var.run();
                return true;
            case 3:
                wv0 wv0Var = (wv0) obj;
                if (i != 5) {
                    return false;
                }
                wv0Var.H0();
                return true;
            case 4:
                nh1 nh1Var = (nh1) obj;
                if (i != 5) {
                    return false;
                }
                nh1Var.b.d.requestFocus();
                u04 u04Var = nh1Var.b.d;
                u04Var.setSelection(u04Var.length());
                return true;
            case 5:
                uh1 uh1Var = (uh1) obj;
                if (i != 6 || (y4bVar = uh1Var.c.a) == null) {
                    return false;
                }
                y4bVar.performClick();
                return true;
            case 6:
                yx1 yx1Var = (yx1) obj;
                if (i == 6) {
                    yx8 yx8Var = yx1Var.Vd;
                    if (yx8Var != null && (eg2Var = yx8Var.n) != null) {
                        yx1Var.Ra(eg2Var);
                        return true;
                    }
                } else {
                    yx1Var.getClass();
                }
                return false;
            case 7:
                t72 t72Var = (t72) obj;
                if (i == 6) {
                    f81 f81Var = t72Var.D0;
                    if (f81Var.h0) {
                        f81Var.performClick();
                        return true;
                    }
                }
                return false;
            case 8:
                jd2 jd2Var = (jd2) obj;
                if (i != 6 || (y4bVar2 = jd2Var.a) == null) {
                    return false;
                }
                y4bVar2.performClick();
                return true;
            case 9:
                dl2 dl2Var = (dl2) obj;
                wk2 wk2Var = dl2Var.J;
                if (i != 6) {
                    return false;
                }
                dl2Var.y = false;
                cn.r(wk2Var);
                if (TextUtils.isEmpty(dl2Var.f.getText())) {
                    dl2Var.H = null;
                    dl2Var.d.b();
                    dl2Var.c.j3.O(true);
                } else {
                    cn.g3(wk2Var);
                }
                dl2Var.n0();
                return true;
            case 10:
                ro2 ro2Var = (ro2) obj;
                if (i != 5) {
                    return false;
                }
                ro2Var.a();
                return true;
            case 11:
                u04 u04Var2 = ((v04) obj).d;
                if (i != 5) {
                    return false;
                }
                u04Var2.requestFocus();
                u04Var2.setSelection(u04Var2.length());
                return true;
            case 12:
                p53 p53Var = (p53) obj;
                if (i != 6) {
                    return false;
                }
                p53Var.run();
                return true;
            case 13:
                t65 t65Var = (t65) obj;
                if (i != 3) {
                    return false;
                }
                t65Var.y = textView.getText().toString();
                t65Var.f();
                t65Var.i(t65Var.y);
                cn.x1(textView);
                t65Var.g();
                return true;
            case 14:
                ep5 ep5Var = (ep5) obj;
                if (i == 6 && ep5Var.A0()) {
                    return true;
                }
                return false;
            case 15:
                ys6 ys6Var = (ys6) obj;
                if (i != 5) {
                    return false;
                }
                ys6Var.h(null);
                return true;
            case 16:
                ft6 ft6Var = (ft6) obj;
                if (i != 5) {
                    return false;
                }
                ft6Var.h(null);
                return true;
            case 17:
                tt6 tt6Var = (tt6) obj;
                if (i != 5) {
                    return false;
                }
                tt6Var.h(null);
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
                ag8 ag8Var = (ag8) obj;
                if (i != 6) {
                    return false;
                }
                ag8Var.n(false);
                return true;
            case 20:
                sh8 sh8Var = (sh8) obj;
                if (i != 5) {
                    return false;
                }
                sh8Var.h(null);
                return true;
            case 21:
                gf9 gf9Var = (gf9) obj;
                if (i == 5) {
                    int intValue = ((Integer) textView.getTag()).intValue() + 1;
                    EditTextBoldCursor[] editTextBoldCursorArr = gf9Var.a;
                    if (intValue >= editTextBoldCursorArr.length) {
                        return true;
                    }
                    editTextBoldCursorArr[intValue].requestFocus();
                    return true;
                } else if (i != 6) {
                    return false;
                } else {
                    gf9Var.finishFragment();
                    return true;
                }
            case 22:
                sk skVar = (sk) obj;
                if (i != 6) {
                    return false;
                }
                skVar.k1.a.callOnClick();
                return true;
            case 23:
                px9 px9Var = (px9) obj;
                if (i != 5 || (ox9Var = px9Var.i2) == null || px9Var.r2) {
                    return false;
                }
                if (px9Var.o2) {
                    px9Var.N();
                    return true;
                }
                ox9Var.F1(px9Var);
                return true;
            case 24:
                ad adVar = ((iea) obj).d;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    adVar.m();
                    cn.x1(adVar);
                }
                return false;
            case 25:
                nka nkaVar = (nka) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    cn.x1(nkaVar.W1);
                }
                return false;
            case 26:
                jxa jxaVar = (jxa) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    cn.x1(jxaVar.s2.r);
                }
                return false;
            case 27:
                ((v4b) obj).Q(i, keyEvent);
                return false;
            case 28:
                i0 i0Var = (i0) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    cn.x1(i0Var.b);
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
