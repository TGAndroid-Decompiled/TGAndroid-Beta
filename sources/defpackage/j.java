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
        hoa hoaVar;
        bd2 bd2Var;
        hoa hoaVar2;
        ui9 ui9Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) obj;
                if (i != 3) {
                    return false;
                }
                hm.t1(editTextBoldCursor);
                return true;
            case 1:
                r7 r7Var = (r7) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    hm.t1(r7Var.e);
                    n7 n7Var = r7Var.I;
                    if (n7Var != null) {
                        n7Var.k(r7Var.e);
                    }
                }
                return false;
            case 2:
                hm.t1(((xc) obj).a);
                return true;
            case 3:
                rb7 rb7Var = (rb7) obj;
                if (i != 6) {
                    return false;
                }
                rb7Var.run();
                return true;
            case 4:
                au0 au0Var = (au0) obj;
                if (i != 5) {
                    return false;
                }
                au0Var.z0();
                return true;
            case 5:
                pf1 pf1Var = (pf1) obj;
                if (i != 6 || (hoaVar = pf1Var.c.a) == null) {
                    return false;
                }
                hoaVar.performClick();
                return true;
            case 6:
                zv1 zv1Var = (zv1) obj;
                if (i == 6) {
                    jj8 jj8Var = zv1Var.Bd;
                    if (jj8Var == null || (bd2Var = jj8Var.n) == null) {
                        return false;
                    }
                    zv1Var.La(bd2Var);
                    return true;
                }
                zv1Var.getClass();
                return false;
            case 7:
                i52 i52Var = (i52) obj;
                if (i != 6) {
                    return false;
                }
                c61 c61Var = i52Var.p0;
                if (!c61Var.e0) {
                    return false;
                }
                c61Var.performClick();
                return true;
            case 8:
                ja2 ja2Var = (ja2) obj;
                if (i != 6 || (hoaVar2 = ja2Var.a) == null) {
                    return false;
                }
                hoaVar2.performClick();
                return true;
            case 9:
                sh2 sh2Var = (sh2) obj;
                lh2 lh2Var = sh2Var.G;
                if (i != 6) {
                    return false;
                }
                sh2Var.y = false;
                hm.r(lh2Var);
                if (TextUtils.isEmpty(sh2Var.f.getText())) {
                    sh2Var.E = null;
                    sh2Var.d.b();
                    sh2Var.c.g3.O(true);
                } else {
                    hm.c3(lh2Var);
                }
                sh2Var.g0();
                return true;
            case 10:
                il2 il2Var = (il2) obj;
                if (i != 5) {
                    return false;
                }
                il2Var.a();
                return true;
            case 11:
                hv3 hv3Var = ((iv3) obj).d;
                if (i != 5) {
                    return false;
                }
                hv3Var.requestFocus();
                hv3Var.setSelection(hv3Var.length());
                return true;
            case 12:
                v13 v13Var = (v13) obj;
                if (i != 6) {
                    return false;
                }
                v13Var.run();
                return true;
            case 13:
                le5 le5Var = (le5) obj;
                if (i != 6 || !le5Var.s0()) {
                    return false;
                }
                return true;
            case 14:
                mh6 mh6Var = (mh6) obj;
                if (i != 5) {
                    return false;
                }
                mh6Var.h(null);
                return true;
            case 15:
                th6 th6Var = (th6) obj;
                if (i != 5) {
                    return false;
                }
                th6Var.h(null);
                return true;
            case 16:
                gi6 gi6Var = (gi6) obj;
                if (i != 5) {
                    return false;
                }
                gi6Var.h(null);
                return true;
            case 17:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                boolean z = passcodeActivity.F;
                if (!z) {
                    passcodeActivity.v0();
                } else if (!z) {
                    return false;
                } else {
                    passcodeActivity.u0();
                }
                return true;
            case 18:
                o18 o18Var = (o18) obj;
                if (i != 6) {
                    return false;
                }
                o18Var.n(false);
                return true;
            case 19:
                f38 f38Var = (f38) obj;
                if (i != 5) {
                    return false;
                }
                f38Var.h(null);
                return true;
            case 20:
                d09 d09Var = (d09) obj;
                if (i == 5) {
                    int intValue = ((Integer) textView.getTag()).intValue() + 1;
                    EditTextBoldCursor[] editTextBoldCursorArr = d09Var.a;
                    if (intValue < editTextBoldCursorArr.length) {
                        editTextBoldCursorArr[intValue].requestFocus();
                    }
                } else if (i != 6) {
                    return false;
                } else {
                    d09Var.finishFragment();
                }
                return true;
            case 21:
                xj xjVar = (xj) obj;
                if (i != 6) {
                    return false;
                }
                xjVar.l1.a.callOnClick();
                return true;
            case 22:
                vi9 vi9Var = (vi9) obj;
                if (i != 5 || (ui9Var = vi9Var.f2) == null || vi9Var.o2) {
                    return false;
                }
                if (vi9Var.l2) {
                    vi9Var.M();
                } else {
                    ui9Var.P(vi9Var);
                }
                return true;
            case 23:
                wc wcVar = ((uy9) obj).d;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    wcVar.m();
                    hm.t1(wcVar);
                }
                return false;
            case 24:
                u4a u4aVar = (u4a) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    hm.t1(u4aVar.X1);
                }
                return false;
            case 25:
                dha dhaVar = (dha) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    hm.t1(dhaVar.t2.r);
                }
                return false;
            case 26:
                ((eoa) obj).E(i, keyEvent);
                return false;
            case 27:
                h0 h0Var = (h0) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    hm.t1(h0Var.b);
                }
                return false;
            case 28:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                if (i != 5 && i != 6) {
                    return false;
                }
                twoStepVerificationActivity.y0();
                return true;
            default:
                yec yecVar = (yec) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    hm.t1(yecVar.L);
                }
                return false;
        }
    }
}
