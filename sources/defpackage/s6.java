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
        pta ptaVar;
        od2 od2Var;
        pta ptaVar2;
        co9 co9Var;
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
                cf7 cf7Var = (cf7) obj;
                if (i != 6) {
                    return false;
                }
                cf7Var.run();
                return true;
            case 3:
                ru0 ru0Var = (ru0) obj;
                if (i != 5) {
                    return false;
                }
                ru0Var.H0();
                return true;
            case 4:
                zf1 zf1Var = (zf1) obj;
                if (i != 5) {
                    return false;
                }
                zf1Var.b.d.requestFocus();
                ox3 ox3Var = zf1Var.b.d;
                ox3Var.setSelection(ox3Var.length());
                return true;
            case 5:
                gg1 gg1Var = (gg1) obj;
                if (i != 6 || (ptaVar = gg1Var.c.a) == null) {
                    return false;
                }
                ptaVar.performClick();
                return true;
            case 6:
                yv1 yv1Var = (yv1) obj;
                if (i == 6) {
                    jp8 jp8Var = yv1Var.Wd;
                    if (jp8Var != null && (od2Var = jp8Var.n) != null) {
                        yv1Var.Va(od2Var);
                        return true;
                    }
                } else {
                    yv1Var.getClass();
                }
                return false;
            case 7:
                m52 m52Var = (m52) obj;
                if (i == 6) {
                    v61 v61Var = m52Var.D0;
                    if (v61Var.h0) {
                        v61Var.performClick();
                        return true;
                    }
                }
                return false;
            case 8:
                ab2 ab2Var = (ab2) obj;
                if (i != 6 || (ptaVar2 = ab2Var.a) == null) {
                    return false;
                }
                ptaVar2.performClick();
                return true;
            case 9:
                hi2 hi2Var = (hi2) obj;
                ai2 ai2Var = hi2Var.J;
                if (i != 6) {
                    return false;
                }
                hi2Var.y = false;
                nm.r(ai2Var);
                if (TextUtils.isEmpty(hi2Var.f.getText())) {
                    hi2Var.H = null;
                    hi2Var.d.b();
                    hi2Var.c.j3.O(true);
                } else {
                    nm.h3(ai2Var);
                }
                hi2Var.o0();
                return true;
            case 10:
                ul2 ul2Var = (ul2) obj;
                if (i != 5) {
                    return false;
                }
                ul2Var.a();
                return true;
            case 11:
                ox3 ox3Var2 = ((px3) obj).d;
                if (i != 5) {
                    return false;
                }
                ox3Var2.requestFocus();
                ox3Var2.setSelection(ox3Var2.length());
                return true;
            case 12:
                m23 m23Var = (m23) obj;
                if (i != 6) {
                    return false;
                }
                m23Var.run();
                return true;
            case 13:
                m25 m25Var = (m25) obj;
                if (i != 3) {
                    return false;
                }
                m25Var.y = textView.getText().toString();
                m25Var.f();
                m25Var.i(m25Var.y);
                nm.x1(textView);
                m25Var.g();
                return true;
            case 14:
                jj5 jj5Var = (jj5) obj;
                if (i == 6 && jj5Var.A0()) {
                    return true;
                }
                return false;
            case 15:
                jm6 jm6Var = (jm6) obj;
                if (i != 5) {
                    return false;
                }
                jm6Var.h(null);
                return true;
            case 16:
                qm6 qm6Var = (qm6) obj;
                if (i != 5) {
                    return false;
                }
                qm6Var.h(null);
                return true;
            case 17:
                en6 en6Var = (en6) obj;
                if (i != 5) {
                    return false;
                }
                en6Var.h(null);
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
                a88 a88Var = (a88) obj;
                if (i != 6) {
                    return false;
                }
                a88Var.n(false);
                return true;
            case 20:
                q98 q98Var = (q98) obj;
                if (i != 5) {
                    return false;
                }
                q98Var.h(null);
                return true;
            case 21:
                d69 d69Var = (d69) obj;
                if (i == 5) {
                    int intValue = ((Integer) textView.getTag()).intValue() + 1;
                    EditTextBoldCursor[] editTextBoldCursorArr = d69Var.a;
                    if (intValue >= editTextBoldCursorArr.length) {
                        return true;
                    }
                    editTextBoldCursorArr[intValue].requestFocus();
                    return true;
                } else if (i != 6) {
                    return false;
                } else {
                    d69Var.finishFragment();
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
                do9 do9Var = (do9) obj;
                if (i != 5 || (co9Var = do9Var.i2) == null || do9Var.r2) {
                    return false;
                }
                if (do9Var.o2) {
                    do9Var.N();
                    return true;
                }
                co9Var.w1(do9Var);
                return true;
            case 24:
                wc wcVar = ((g4a) obj).d;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    wcVar.m();
                    nm.x1(wcVar);
                }
                return false;
            case 25:
                daa daaVar = (daa) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    nm.x1(daaVar.W1);
                }
                return false;
            case 26:
                rma rmaVar = (rma) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    nm.x1(rmaVar.s2.r);
                }
                return false;
            case 27:
                ((mta) obj).R(i, keyEvent);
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
