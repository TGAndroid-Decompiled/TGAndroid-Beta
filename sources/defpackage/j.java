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
        oqa oqaVar;
        yc2 yc2Var;
        oqa oqaVar2;
        wk9 wk9Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) obj;
                if (i != 3) {
                    return false;
                }
                gl.u1(editTextBoldCursor);
                return true;
            case 1:
                r7 r7Var = (r7) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    gl.u1(r7Var.e);
                    n7 n7Var = r7Var.I;
                    if (n7Var != null) {
                        n7Var.k(r7Var.e);
                    }
                }
                return false;
            case 2:
                yc7 yc7Var = (yc7) obj;
                if (i != 6) {
                    return false;
                }
                yc7Var.run();
                return true;
            case 3:
                mt0 mt0Var = (mt0) obj;
                if (i != 5) {
                    return false;
                }
                mt0Var.z0();
                return true;
            case 4:
                df1 df1Var = (df1) obj;
                if (i != 6 || (oqaVar = df1Var.c.a) == null) {
                    return false;
                }
                oqaVar.performClick();
                return true;
            case 5:
                ov1 ov1Var = (ov1) obj;
                if (i == 6) {
                    nl8 nl8Var = ov1Var.Cd;
                    if (nl8Var != null && (yc2Var = nl8Var.n) != null) {
                        ov1Var.Ka(yc2Var);
                        return true;
                    }
                } else {
                    ov1Var.getClass();
                }
                return false;
            case 6:
                c52 c52Var = (c52) obj;
                if (i == 6) {
                    o51 o51Var = c52Var.A0;
                    if (o51Var.e0) {
                        o51Var.performClick();
                        return true;
                    }
                }
                return false;
            case 7:
                ha2 ha2Var = (ha2) obj;
                if (i != 6 || (oqaVar2 = ha2Var.a) == null) {
                    return false;
                }
                oqaVar2.performClick();
                return true;
            case 8:
                oh2 oh2Var = (oh2) obj;
                ih2 ih2Var = oh2Var.G;
                if (i != 6) {
                    return false;
                }
                oh2Var.y = false;
                gl.r(ih2Var);
                if (TextUtils.isEmpty(oh2Var.f.getText())) {
                    oh2Var.E = null;
                    oh2Var.d.b();
                    oh2Var.c.g3.O(true);
                } else {
                    gl.d3(ih2Var);
                }
                oh2Var.g0();
                return true;
            case 9:
                dl2 dl2Var = (dl2) obj;
                if (i != 5) {
                    return false;
                }
                dl2Var.a();
                return true;
            case 10:
                gv3 gv3Var = ((hv3) obj).d;
                if (i != 5) {
                    return false;
                }
                gv3Var.requestFocus();
                gv3Var.setSelection(gv3Var.length());
                return true;
            case 11:
                t13 t13Var = (t13) obj;
                if (i != 6) {
                    return false;
                }
                t13Var.run();
                return true;
            case 12:
                rf5 rf5Var = (rf5) obj;
                if (i == 6 && rf5Var.s0()) {
                    return true;
                }
                return false;
            case 13:
                si6 si6Var = (si6) obj;
                if (i != 5) {
                    return false;
                }
                si6Var.h(null);
                return true;
            case 14:
                zi6 zi6Var = (zi6) obj;
                if (i != 5) {
                    return false;
                }
                zi6Var.h(null);
                return true;
            case 15:
                mj6 mj6Var = (mj6) obj;
                if (i != 5) {
                    return false;
                }
                mj6Var.h(null);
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
                o38 o38Var = (o38) obj;
                if (i != 6) {
                    return false;
                }
                o38Var.n(false);
                return true;
            case 18:
                h58 h58Var = (h58) obj;
                if (i != 5) {
                    return false;
                }
                h58Var.h(null);
                return true;
            case 19:
                i29 i29Var = (i29) obj;
                if (i == 5) {
                    int intValue = ((Integer) textView.getTag()).intValue() + 1;
                    EditTextBoldCursor[] editTextBoldCursorArr = i29Var.a;
                    if (intValue >= editTextBoldCursorArr.length) {
                        return true;
                    }
                    editTextBoldCursorArr[intValue].requestFocus();
                    return true;
                } else if (i != 6) {
                    return false;
                } else {
                    i29Var.finishFragment();
                    return true;
                }
            case 20:
                wi wiVar = (wi) obj;
                if (i != 6) {
                    return false;
                }
                wiVar.h1.a.callOnClick();
                return true;
            case 21:
                xk9 xk9Var = (xk9) obj;
                if (i != 5 || (wk9Var = xk9Var.f2) == null || xk9Var.o2) {
                    return false;
                }
                if (xk9Var.l2) {
                    xk9Var.M();
                    return true;
                }
                wk9Var.W(xk9Var);
                return true;
            case 22:
                jt0 jt0Var = ((x0a) obj).d;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    jt0Var.m();
                    gl.u1(jt0Var);
                }
                return false;
            case 23:
                x6a x6aVar = (x6a) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    gl.u1(x6aVar.T1);
                }
                return false;
            case 24:
                jja jjaVar = (jja) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    gl.u1(jjaVar.p2.r);
                }
                return false;
            case 25:
                ((lqa) obj).R(i, keyEvent);
                return false;
            case 26:
                h0 h0Var = (h0) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    gl.u1(h0Var.b);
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
                chc chcVar = (chc) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    gl.u1(chcVar.L);
                }
                return false;
            default:
                yyc yycVar = (yyc) obj;
                if (i != 3) {
                    return false;
                }
                gl.u1(yycVar.b);
                return true;
        }
    }
}
