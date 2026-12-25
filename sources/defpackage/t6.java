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
        y3b y3bVar;
        dg2 dg2Var;
        y3b y3bVar2;
        ow9 ow9Var;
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
                xl7 xl7Var = (xl7) obj;
                if (i != 6) {
                    return false;
                }
                xl7Var.run();
                return true;
            case 3:
                vv0 vv0Var = (vv0) obj;
                if (i != 5) {
                    return false;
                }
                vv0Var.H0();
                return true;
            case 4:
                lh1 lh1Var = (lh1) obj;
                if (i != 5) {
                    return false;
                }
                lh1Var.b.d.requestFocus();
                s04 s04Var = lh1Var.b.d;
                s04Var.setSelection(s04Var.length());
                return true;
            case 5:
                sh1 sh1Var = (sh1) obj;
                if (i != 6 || (y3bVar = sh1Var.c.a) == null) {
                    return false;
                }
                y3bVar.performClick();
                return true;
            case 6:
                wx1 wx1Var = (wx1) obj;
                if (i == 6) {
                    yw8 yw8Var = wx1Var.Vd;
                    if (yw8Var != null && (dg2Var = yw8Var.n) != null) {
                        wx1Var.Sa(dg2Var);
                        return true;
                    }
                } else {
                    wx1Var.getClass();
                }
                return false;
            case 7:
                r72 r72Var = (r72) obj;
                if (i == 6) {
                    d81 d81Var = r72Var.D0;
                    if (d81Var.h0) {
                        d81Var.performClick();
                        return true;
                    }
                }
                return false;
            case 8:
                id2 id2Var = (id2) obj;
                if (i != 6 || (y3bVar2 = id2Var.a) == null) {
                    return false;
                }
                y3bVar2.performClick();
                return true;
            case 9:
                bl2 bl2Var = (bl2) obj;
                uk2 uk2Var = bl2Var.J;
                if (i != 6) {
                    return false;
                }
                bl2Var.y = false;
                cn.r(uk2Var);
                if (TextUtils.isEmpty(bl2Var.f.getText())) {
                    bl2Var.H = null;
                    bl2Var.d.b();
                    bl2Var.c.j3.O(true);
                } else {
                    cn.g3(uk2Var);
                }
                bl2Var.n0();
                return true;
            case 10:
                po2 po2Var = (po2) obj;
                if (i != 5) {
                    return false;
                }
                po2Var.a();
                return true;
            case 11:
                s04 s04Var2 = ((t04) obj).d;
                if (i != 5) {
                    return false;
                }
                s04Var2.requestFocus();
                s04Var2.setSelection(s04Var2.length());
                return true;
            case 12:
                n53 n53Var = (n53) obj;
                if (i != 6) {
                    return false;
                }
                n53Var.run();
                return true;
            case 13:
                q65 q65Var = (q65) obj;
                if (i != 3) {
                    return false;
                }
                q65Var.y = textView.getText().toString();
                q65Var.f();
                q65Var.i(q65Var.y);
                cn.x1(textView);
                q65Var.g();
                return true;
            case 14:
                ap5 ap5Var = (ap5) obj;
                if (i == 6 && ap5Var.A0()) {
                    return true;
                }
                return false;
            case 15:
                vs6 vs6Var = (vs6) obj;
                if (i != 5) {
                    return false;
                }
                vs6Var.h(null);
                return true;
            case 16:
                ct6 ct6Var = (ct6) obj;
                if (i != 5) {
                    return false;
                }
                ct6Var.h(null);
                return true;
            case 17:
                qt6 qt6Var = (qt6) obj;
                if (i != 5) {
                    return false;
                }
                qt6Var.h(null);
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
                af8 af8Var = (af8) obj;
                if (i != 6) {
                    return false;
                }
                af8Var.n(false);
                return true;
            case 20:
                sg8 sg8Var = (sg8) obj;
                if (i != 5) {
                    return false;
                }
                sg8Var.h(null);
                return true;
            case 21:
                he9 he9Var = (he9) obj;
                if (i == 5) {
                    int intValue = ((Integer) textView.getTag()).intValue() + 1;
                    EditTextBoldCursor[] editTextBoldCursorArr = he9Var.a;
                    if (intValue >= editTextBoldCursorArr.length) {
                        return true;
                    }
                    editTextBoldCursorArr[intValue].requestFocus();
                    return true;
                } else if (i != 6) {
                    return false;
                } else {
                    he9Var.finishFragment();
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
                pw9 pw9Var = (pw9) obj;
                if (i != 5 || (ow9Var = pw9Var.i2) == null || pw9Var.r2) {
                    return false;
                }
                if (pw9Var.o2) {
                    pw9Var.N();
                    return true;
                }
                ow9Var.E1(pw9Var);
                return true;
            case 24:
                ad adVar = ((ida) obj).d;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    adVar.m();
                    cn.x1(adVar);
                }
                return false;
            case 25:
                mja mjaVar = (mja) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    cn.x1(mjaVar.W1);
                }
                return false;
            case 26:
                jwa jwaVar = (jwa) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    cn.x1(jwaVar.s2.r);
                }
                return false;
            case 27:
                ((v3b) obj).R(i, keyEvent);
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
