package defpackage;

import android.app.Activity;
import java.io.IOException;
import java.util.Locale;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class lh implements te, zt2 {
    public final byte a = 3;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public lh(yq yqVar, ud6 ud6Var, ax6 ax6Var, IOException iOException, boolean z) {
        this.c = yqVar;
        this.d = ud6Var;
        this.e = ax6Var;
        this.f = iOException;
        this.b = z;
    }

    @Override
    public final void accept(Object obj) {
        yq yqVar = (yq) this.c;
        ((o37) obj).w(yqVar.b, (k37) yqVar.c, (ud6) this.d, (ax6) this.e, (IOException) this.f, this.b);
    }

    @Override
    public final void q(bf bfVar, int i) {
        int i2;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                vv7 vv7Var = (vv7) obj4;
                vv7 vv7Var2 = (vv7) obj3;
                vv7 vv7Var3 = (vv7) obj2;
                ug ugVar = (ug) obj;
                if (z) {
                    sk.d(vv7Var, vv7Var2, vv7Var3);
                }
                int value = vv7Var3.getValue();
                int value2 = vv7Var2.getValue();
                int value3 = vv7Var.getValue();
                x68 x68Var = (x68) ugVar.c;
                int i3 = ugVar.b;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) ugVar.d;
                if (i3 == 8) {
                    int[] iArr = x68Var.y;
                    iArr[0] = value;
                    iArr[1] = value2 + 1;
                    iArr[2] = value3;
                }
                editTextBoldCursor.setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(value3), Integer.valueOf(value2 + 1), Integer.valueOf(value)));
                return;
            case 1:
                iu1 iu1Var = (iu1) obj4;
                bed bedVar = (bed) obj;
                wu1 wu1Var = iu1Var.a;
                x0 x0Var = new x0(iu1Var, (hc2) obj3, (byte) 27);
                if (((boolean[]) obj2)[0]) {
                    if (!z && (bedVar == null || !bedVar.sensitive_can_change)) {
                        x0Var.a(Boolean.TRUE);
                        return;
                    }
                    Activity parentActivity = wu1Var.getParentActivity();
                    i2 = ((e) wu1Var).currentAccount;
                    ThemeActivity.Q0(i2, wu1Var.getResourceProvider(), new x0(iu1Var, x0Var, (byte) 28), parentActivity);
                    return;
                }
                x0Var.a(Boolean.FALSE);
                return;
            default:
                wu1 wu1Var2 = (wu1) obj;
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                kv1 kv1Var = new kv1(wu1Var2, (z77) obj3, (hba) obj4, (TL_keyboard.KeyboardButtonProto) obj2, twoStepVerificationActivity, this.b);
                twoStepVerificationActivity.c0 = (byte) 0;
                twoStepVerificationActivity.e0 = kv1Var;
                wu1Var2.presentFragment(twoStepVerificationActivity);
                return;
        }
    }

    public lh(iu1 iu1Var, hc2 hc2Var, boolean[] zArr, boolean z, bed bedVar) {
        this.c = iu1Var;
        this.d = hc2Var;
        this.e = zArr;
        this.b = z;
        this.f = bedVar;
    }

    public lh(hba hbaVar, boolean z, z77 z77Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, wu1 wu1Var) {
        this.c = hbaVar;
        this.b = z;
        this.d = z77Var;
        this.e = keyboardButtonProto;
        this.f = wu1Var;
    }

    public lh(boolean z, vv7 vv7Var, vv7 vv7Var2, vv7 vv7Var3, ug ugVar) {
        this.b = z;
        this.c = vv7Var;
        this.d = vv7Var2;
        this.e = vv7Var3;
        this.f = ugVar;
    }
}
