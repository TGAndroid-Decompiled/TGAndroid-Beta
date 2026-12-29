package defpackage;

import android.text.TextUtils;
import android.view.KeyEvent;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.i0;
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
        jva jvaVar;
        pd2 pd2Var;
        jva jvaVar2;
        vp9 vp9Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                r7 r7Var = (r7) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    nm.x1(r7Var.e);
                    n7 n7Var = r7Var.L;
                    if (n7Var != null) {
                        n7Var.k(r7Var.e);
                    }
                }
                return false;
            case 1:
                nm.x1(((xc) obj).a);
                return true;
            case 2:
                jg7 jg7Var = (jg7) obj;
                if (i != 6) {
                    return false;
                }
                jg7Var.run();
                return true;
            case 3:
                ru0 ru0Var = (ru0) obj;
                if (i != 5) {
                    return false;
                }
                ru0Var.H0();
                return true;
            case 4:
                ag1 ag1Var = (ag1) obj;
                if (i != 5) {
                    return false;
                }
                ag1Var.b.d.requestFocus();
                px3 px3Var = ag1Var.b.d;
                px3Var.setSelection(px3Var.length());
                return true;
            case 5:
                hg1 hg1Var = (hg1) obj;
                if (i != 6 || (jvaVar = hg1Var.c.a) == null) {
                    return false;
                }
                jvaVar.performClick();
                return true;
            case 6:
                yv1 yv1Var = (yv1) obj;
                if (i == 6) {
                    br8 br8Var = yv1Var.Wd;
                    if (br8Var != null && (pd2Var = br8Var.n) != null) {
                        yv1Var.Va(pd2Var);
                        return true;
                    }
                } else {
                    yv1Var.getClass();
                }
                return false;
            case 7:
                n52 n52Var = (n52) obj;
                if (i == 6) {
                    w61 w61Var = n52Var.D0;
                    if (w61Var.h0) {
                        w61Var.performClick();
                        return true;
                    }
                }
                return false;
            case 8:
                bb2 bb2Var = (bb2) obj;
                if (i != 6 || (jvaVar2 = bb2Var.a) == null) {
                    return false;
                }
                jvaVar2.performClick();
                return true;
            case 9:
                ii2 ii2Var = (ii2) obj;
                bi2 bi2Var = ii2Var.J;
                if (i != 6) {
                    return false;
                }
                ii2Var.y = false;
                nm.r(bi2Var);
                if (TextUtils.isEmpty(ii2Var.f.getText())) {
                    ii2Var.H = null;
                    ii2Var.d.b();
                    ii2Var.c.j3.O(true);
                } else {
                    nm.h3(bi2Var);
                }
                ii2Var.o0();
                return true;
            case 10:
                vl2 vl2Var = (vl2) obj;
                if (i != 5) {
                    return false;
                }
                vl2Var.a();
                return true;
            case 11:
                px3 px3Var2 = ((qx3) obj).d;
                if (i != 5) {
                    return false;
                }
                px3Var2.requestFocus();
                px3Var2.setSelection(px3Var2.length());
                return true;
            case 12:
                n23 n23Var = (n23) obj;
                if (i != 6) {
                    return false;
                }
                n23Var.run();
                return true;
            case 13:
                n25 n25Var = (n25) obj;
                if (i != 3) {
                    return false;
                }
                n25Var.y = textView.getText().toString();
                n25Var.f();
                n25Var.i(n25Var.y);
                nm.x1(textView);
                n25Var.g();
                return true;
            case 14:
                lj5 lj5Var = (lj5) obj;
                if (i == 6 && lj5Var.A0()) {
                    return true;
                }
                return false;
            case 15:
                en6 en6Var = (en6) obj;
                if (i != 5) {
                    return false;
                }
                en6Var.h(null);
                return true;
            case 16:
                mn6 mn6Var = (mn6) obj;
                if (i != 5) {
                    return false;
                }
                mn6Var.h(null);
                return true;
            case 17:
                bo6 bo6Var = (bo6) obj;
                if (i != 5) {
                    return false;
                }
                bo6Var.h(null);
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
                r98 r98Var = (r98) obj;
                if (i != 6) {
                    return false;
                }
                r98Var.n(false);
                return true;
            case 20:
                ib8 ib8Var = (ib8) obj;
                if (i != 5) {
                    return false;
                }
                ib8Var.h(null);
                return true;
            case 21:
                w79 w79Var = (w79) obj;
                if (i == 5) {
                    int intValue = ((Integer) textView.getTag()).intValue() + 1;
                    EditTextBoldCursor[] editTextBoldCursorArr = w79Var.a;
                    if (intValue >= editTextBoldCursorArr.length) {
                        return true;
                    }
                    editTextBoldCursorArr[intValue].requestFocus();
                    return true;
                } else if (i != 6) {
                    return false;
                } else {
                    w79Var.finishFragment();
                    return true;
                }
            case 22:
                gk gkVar = (gk) obj;
                if (i != 6) {
                    return false;
                }
                gkVar.k1.a.callOnClick();
                return true;
            case 23:
                wp9 wp9Var = (wp9) obj;
                if (i != 5 || (vp9Var = wp9Var.i2) == null || wp9Var.r2) {
                    return false;
                }
                if (wp9Var.o2) {
                    wp9Var.N();
                    return true;
                }
                vp9Var.C1(wp9Var);
                return true;
            case 24:
                wc wcVar = ((b6a) obj).d;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    wcVar.m();
                    nm.x1(wcVar);
                }
                return false;
            case 25:
                yba ybaVar = (yba) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    nm.x1(ybaVar.W1);
                }
                return false;
            case 26:
                noa noaVar = (noa) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    nm.x1(noaVar.s2.r);
                }
                return false;
            case 27:
                ((gva) obj).R(i, keyEvent);
                return false;
            case 28:
                i0 i0Var = (i0) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    nm.x1(i0Var.b);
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
