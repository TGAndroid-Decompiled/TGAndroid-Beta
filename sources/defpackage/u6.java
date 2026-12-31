package defpackage;

import android.text.TextUtils;
import android.view.KeyEvent;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.i0;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class u6 implements TextView.OnEditorActionListener {
    public final byte a;
    public final Object b;

    public u6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        soa soaVar;
        hc2 hc2Var;
        soa soaVar2;
        fk9 fk9Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                t7 t7Var = (t7) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    pm.x1(t7Var.e);
                    p7 p7Var = t7Var.L;
                    if (p7Var != null) {
                        p7Var.k(t7Var.e);
                    }
                }
                return false;
            case 1:
                pm.x1(((zc) obj).a);
                return true;
            case 2:
                ic7 ic7Var = (ic7) obj;
                if (i != 6) {
                    return false;
                }
                ic7Var.run();
                return true;
            case 3:
                gu0 gu0Var = (gu0) obj;
                if (i != 5) {
                    return false;
                }
                gu0Var.H0();
                return true;
            case 4:
                lf1 lf1Var = (lf1) obj;
                if (i != 5) {
                    return false;
                }
                lf1Var.b.d.requestFocus();
                yv3 yv3Var = lf1Var.b.d;
                yv3Var.setSelection(yv3Var.length());
                return true;
            case 5:
                sf1 sf1Var = (sf1) obj;
                if (i != 6 || (soaVar = sf1Var.c.a) == null) {
                    return false;
                }
                soaVar.performClick();
                return true;
            case 6:
                wu1 wu1Var = (wu1) obj;
                if (i == 6) {
                    hm8 hm8Var = wu1Var.Wd;
                    if (hm8Var != null && (hc2Var = hm8Var.n) != null) {
                        wu1Var.Va(hc2Var);
                        return true;
                    }
                } else {
                    wu1Var.getClass();
                }
                return false;
            case 7:
                j42 j42Var = (j42) obj;
                if (i == 6) {
                    k61 k61Var = j42Var.D0;
                    if (k61Var.h0) {
                        k61Var.performClick();
                        return true;
                    }
                }
                return false;
            case 8:
                u92 u92Var = (u92) obj;
                if (i != 6 || (soaVar2 = u92Var.a) == null) {
                    return false;
                }
                soaVar2.performClick();
                return true;
            case 9:
                vg2 vg2Var = (vg2) obj;
                og2 og2Var = vg2Var.J;
                if (i != 6) {
                    return false;
                }
                vg2Var.y = false;
                pm.r(og2Var);
                if (TextUtils.isEmpty(vg2Var.f.getText())) {
                    vg2Var.H = null;
                    vg2Var.d.b();
                    vg2Var.c.j3.O(true);
                } else {
                    pm.h3(og2Var);
                }
                vg2Var.n0();
                return true;
            case 10:
                ik2 ik2Var = (ik2) obj;
                if (i != 5) {
                    return false;
                }
                ik2Var.a();
                return true;
            case 11:
                yv3 yv3Var2 = ((zv3) obj).d;
                if (i != 5) {
                    return false;
                }
                yv3Var2.requestFocus();
                yv3Var2.setSelection(yv3Var2.length());
                return true;
            case 12:
                y03 y03Var = (y03) obj;
                if (i != 6) {
                    return false;
                }
                y03Var.run();
                return true;
            case 13:
                xz4 xz4Var = (xz4) obj;
                if (i != 3) {
                    return false;
                }
                xz4Var.y = textView.getText().toString();
                xz4Var.f();
                xz4Var.i(xz4Var.y);
                pm.x1(textView);
                xz4Var.g();
                return true;
            case 14:
                mg5 mg5Var = (mg5) obj;
                if (i == 6 && mg5Var.z0()) {
                    return true;
                }
                return false;
            case 15:
                nj6 nj6Var = (nj6) obj;
                if (i != 5) {
                    return false;
                }
                nj6Var.h(null);
                return true;
            case 16:
                vj6 vj6Var = (vj6) obj;
                if (i != 5) {
                    return false;
                }
                vj6Var.h(null);
                return true;
            case 17:
                kk6 kk6Var = (kk6) obj;
                if (i != 5) {
                    return false;
                }
                kk6Var.h(null);
                return true;
            case 18:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                boolean z = passcodeActivity.I;
                if (!z) {
                    passcodeActivity.C0();
                    return true;
                } else if (!z) {
                    return false;
                } else {
                    passcodeActivity.B0();
                    return true;
                }
            case 19:
                g58 g58Var = (g58) obj;
                if (i != 6) {
                    return false;
                }
                g58Var.n(false);
                return true;
            case 20:
                t68 t68Var = (t68) obj;
                if (i != 5) {
                    return false;
                }
                t68Var.h(null);
                return true;
            case 21:
                n29 n29Var = (n29) obj;
                if (i == 5) {
                    int intValue = ((Integer) textView.getTag()).intValue() + 1;
                    EditTextBoldCursor[] editTextBoldCursorArr = n29Var.a;
                    if (intValue >= editTextBoldCursorArr.length) {
                        return true;
                    }
                    editTextBoldCursorArr[intValue].requestFocus();
                    return true;
                } else if (i != 6) {
                    return false;
                } else {
                    n29Var.finishFragment();
                    return true;
                }
            case 22:
                ik ikVar = (ik) obj;
                if (i != 6) {
                    return false;
                }
                ikVar.k1.a.callOnClick();
                return true;
            case 23:
                gk9 gk9Var = (gk9) obj;
                if (i != 5 || (fk9Var = gk9Var.i2) == null || gk9Var.r2) {
                    return false;
                }
                if (gk9Var.o2) {
                    gk9Var.N();
                    return true;
                }
                fk9Var.T0(gk9Var);
                return true;
            case 24:
                yc ycVar = ((d0a) obj).d;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    ycVar.m();
                    pm.x1(ycVar);
                }
                return false;
            case 25:
                y5a y5aVar = (y5a) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    pm.x1(y5aVar.W1);
                }
                return false;
            case 26:
                bia biaVar = (bia) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    pm.x1(biaVar.s2.r);
                }
                return false;
            case 27:
                ((poa) obj).R(i, keyEvent);
                return false;
            case 28:
                i0 i0Var = (i0) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    pm.x1(i0Var.b);
                }
                return false;
            default:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                if (i != 5 && i != 6) {
                    return false;
                }
                twoStepVerificationActivity.F0();
                return true;
        }
    }
}
