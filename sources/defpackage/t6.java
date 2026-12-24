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
        gxa gxaVar;
        yd2 yd2Var;
        gxa gxaVar2;
        vq9 vq9Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                t7 t7Var = (t7) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    bm.x1(t7Var.e);
                    p7 p7Var = t7Var.I;
                    if (p7Var != null) {
                        p7Var.k(t7Var.e);
                    }
                }
                return false;
            case 1:
                og7 og7Var = (og7) obj;
                if (i != 6) {
                    return false;
                }
                og7Var.run();
                return true;
            case 2:
                fu0 fu0Var = (fu0) obj;
                if (i != 5) {
                    return false;
                }
                fu0Var.A0();
                return true;
            case 3:
                sf1 sf1Var = (sf1) obj;
                if (i != 5) {
                    return false;
                }
                sf1Var.b.d.requestFocus();
                ax3 ax3Var = sf1Var.b.d;
                ax3Var.setSelection(ax3Var.length());
                return true;
            case 4:
                zf1 zf1Var = (zf1) obj;
                if (i != 6 || (gxaVar = zf1Var.c.a) == null) {
                    return false;
                }
                gxaVar.performClick();
                return true;
            case 5:
                zv1 zv1Var = (zv1) obj;
                if (i == 6) {
                    kr8 kr8Var = zv1Var.Qd;
                    if (kr8Var != null && (yd2Var = kr8Var.n) != null) {
                        zv1Var.Ja(yd2Var);
                        return true;
                    }
                } else {
                    zv1Var.getClass();
                }
                return false;
            case 6:
                o52 o52Var = (o52) obj;
                if (i == 6) {
                    l61 l61Var = o52Var.A0;
                    if (l61Var.e0) {
                        l61Var.performClick();
                        return true;
                    }
                }
                return false;
            case 7:
                eb2 eb2Var = (eb2) obj;
                if (i != 6 || (gxaVar2 = eb2Var.a) == null) {
                    return false;
                }
                gxaVar2.performClick();
                return true;
            case 8:
                wi2 wi2Var = (wi2) obj;
                pi2 pi2Var = wi2Var.G;
                if (i != 6) {
                    return false;
                }
                wi2Var.y = false;
                bm.r(pi2Var);
                if (TextUtils.isEmpty(wi2Var.f.getText())) {
                    wi2Var.E = null;
                    wi2Var.d.b();
                    wi2Var.c.g3.O(true);
                } else {
                    bm.g3(pi2Var);
                }
                wi2Var.g0();
                return true;
            case 9:
                lm2 lm2Var = (lm2) obj;
                if (i != 5) {
                    return false;
                }
                lm2Var.a();
                return true;
            case 10:
                ax3 ax3Var2 = ((bx3) obj).d;
                if (i != 5) {
                    return false;
                }
                ax3Var2.requestFocus();
                ax3Var2.setSelection(ax3Var2.length());
                return true;
            case 11:
                f33 f33Var = (f33) obj;
                if (i != 6) {
                    return false;
                }
                f33Var.run();
                return true;
            case 12:
                s15 s15Var = (s15) obj;
                if (i != 3) {
                    return false;
                }
                s15Var.y = textView.getText().toString();
                s15Var.f();
                s15Var.i(s15Var.y);
                bm.x1(textView);
                s15Var.g();
                return true;
            case 13:
                pj5 pj5Var = (pj5) obj;
                if (i == 6 && pj5Var.t0()) {
                    return true;
                }
                return false;
            case 14:
                vm6 vm6Var = (vm6) obj;
                if (i != 5) {
                    return false;
                }
                vm6Var.h(null);
                return true;
            case 15:
                cn6 cn6Var = (cn6) obj;
                if (i != 5) {
                    return false;
                }
                cn6Var.h(null);
                return true;
            case 16:
                qn6 qn6Var = (qn6) obj;
                if (i != 5) {
                    return false;
                }
                qn6Var.h(null);
                return true;
            case 17:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                boolean z = passcodeActivity.F;
                if (!z) {
                    passcodeActivity.w0();
                    return true;
                } else if (!z) {
                    return false;
                } else {
                    passcodeActivity.v0();
                    return true;
                }
            case 18:
                n98 n98Var = (n98) obj;
                if (i != 6) {
                    return false;
                }
                n98Var.n(false);
                return true;
            case 19:
                fb8 fb8Var = (fb8) obj;
                if (i != 5) {
                    return false;
                }
                fb8Var.h(null);
                return true;
            case 20:
                q89 q89Var = (q89) obj;
                if (i == 5) {
                    int intValue = ((Integer) textView.getTag()).intValue() + 1;
                    EditTextBoldCursor[] editTextBoldCursorArr = q89Var.a;
                    if (intValue >= editTextBoldCursorArr.length) {
                        return true;
                    }
                    editTextBoldCursorArr[intValue].requestFocus();
                    return true;
                } else if (i != 6) {
                    return false;
                } else {
                    q89Var.finishFragment();
                    return true;
                }
            case 21:
                rj rjVar = (rj) obj;
                if (i != 6) {
                    return false;
                }
                rjVar.h1.a.callOnClick();
                return true;
            case 22:
                wq9 wq9Var = (wq9) obj;
                if (i != 5 || (vq9Var = wq9Var.f2) == null || wq9Var.o2) {
                    return false;
                }
                if (wq9Var.l2) {
                    wq9Var.N();
                    return true;
                }
                vq9Var.T1(wq9Var);
                return true;
            case 23:
                cu0 cu0Var = ((y6a) obj).d;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    cu0Var.m();
                    bm.x1(cu0Var);
                }
                return false;
            case 24:
                yca ycaVar = (yca) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    bm.x1(ycaVar.T1);
                }
                return false;
            case 25:
                tpa tpaVar = (tpa) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    bm.x1(tpaVar.p2.r);
                }
                return false;
            case 26:
                ((dxa) obj).P(i, keyEvent);
                return false;
            case 27:
                h0 h0Var = (h0) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    bm.x1(h0Var.b);
                }
                return false;
            case 28:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                if (i != 5 && i != 6) {
                    return false;
                }
                twoStepVerificationActivity.z0();
                return true;
            default:
                lkc lkcVar = (lkc) obj;
                if (i != 5 && i != 6) {
                    return false;
                }
                lkcVar.D0();
                return true;
        }
    }
}
