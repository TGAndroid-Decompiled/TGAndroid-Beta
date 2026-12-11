package defpackage;

import android.app.Activity;
import java.io.IOException;
import java.util.Locale;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class lg implements ud, sv2 {
    public final byte a = 3;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public lg(jq jqVar, dg6 dg6Var, qy6 qy6Var, IOException iOException, boolean z) {
        this.c = jqVar;
        this.d = dg6Var;
        this.e = qy6Var;
        this.f = iOException;
        this.b = z;
    }

    @Override
    public final void accept(Object obj) {
        jq jqVar = (jq) this.c;
        ((f57) obj).w(jqVar.b, (b57) jqVar.c, (dg6) this.d, (qy6) this.e, (IOException) this.f, this.b);
    }

    @Override
    public final void p(ce ceVar, int i) {
        int i2;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                ox7 ox7Var = (ox7) obj4;
                ox7 ox7Var2 = (ox7) obj3;
                ox7 ox7Var3 = (ox7) obj2;
                vf vfVar = (vf) obj;
                if (z) {
                    ck.d(ox7Var, ox7Var2, ox7Var3);
                }
                int value = ox7Var3.getValue();
                int value2 = ox7Var2.getValue();
                int value3 = ox7Var.getValue();
                m88 m88Var = (m88) vfVar.c;
                int i3 = vfVar.b;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) vfVar.d;
                if (i3 == 8) {
                    int[] iArr = m88Var.y;
                    iArr[0] = value;
                    iArr[1] = value2 + 1;
                    iArr[2] = value3;
                }
                editTextBoldCursor.setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(value3), Integer.valueOf(value2 + 1), Integer.valueOf(value)));
                return;
            case 1:
                rv1 rv1Var = (rv1) obj4;
                TL_account.contentSettings contentsettings = (TL_account.contentSettings) obj;
                hw1 hw1Var = rv1Var.a;
                y0 y0Var = new y0(rv1Var, (td2) obj3, (byte) 27);
                if (((boolean[]) obj2)[0]) {
                    if (!z && (contentsettings == null || !contentsettings.sensitive_can_change)) {
                        y0Var.a(Boolean.TRUE);
                        return;
                    }
                    Activity parentActivity = hw1Var.getParentActivity();
                    i2 = ((e) hw1Var).currentAccount;
                    ThemeActivity.I0(i2, hw1Var.getResourceProvider(), new y0(rv1Var, y0Var, (byte) 28), parentActivity);
                    return;
                }
                y0Var.a(Boolean.FALSE);
                return;
            default:
                hw1 hw1Var2 = (hw1) obj;
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                ux1 ux1Var = new ux1(hw1Var2, (ca7) obj3, (ifa) obj4, (TL_keyboard.KeyboardButtonProto) obj2, twoStepVerificationActivity, this.b);
                twoStepVerificationActivity.Z = (byte) 0;
                twoStepVerificationActivity.b0 = ux1Var;
                hw1Var2.presentFragment(twoStepVerificationActivity);
                return;
        }
    }

    public lg(rv1 rv1Var, td2 td2Var, boolean[] zArr, boolean z, TL_account.contentSettings contentsettings) {
        this.c = rv1Var;
        this.d = td2Var;
        this.e = zArr;
        this.b = z;
        this.f = contentsettings;
    }

    public lg(ifa ifaVar, boolean z, ca7 ca7Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, hw1 hw1Var) {
        this.c = ifaVar;
        this.b = z;
        this.d = ca7Var;
        this.e = keyboardButtonProto;
        this.f = hw1Var;
    }

    public lg(boolean z, ox7 ox7Var, ox7 ox7Var2, ox7 ox7Var3, vf vfVar) {
        this.b = z;
        this.c = ox7Var;
        this.d = ox7Var2;
        this.e = ox7Var3;
        this.f = vfVar;
    }
}
