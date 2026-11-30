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
public final class rf implements ed, xt2 {
    public final byte a = 3;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public rf(kp kpVar, nb6 nb6Var, nu6 nu6Var, IOException iOException, boolean z) {
        this.c = kpVar;
        this.d = nb6Var;
        this.e = nu6Var;
        this.f = iOException;
        this.b = z;
    }

    @Override
    public final void accept(Object obj) {
        kp kpVar = (kp) this.c;
        ((d17) obj).w(kpVar.b, (z07) kpVar.c, (nb6) this.d, (nu6) this.e, (IOException) this.f, this.b);
    }

    @Override
    public final void w(hd hdVar, int i) {
        int i2;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                cs7 cs7Var = (cs7) obj4;
                cs7 cs7Var2 = (cs7) obj3;
                cs7 cs7Var3 = (cs7) obj2;
                af afVar = (af) obj;
                if (z) {
                    ij.d(cs7Var, cs7Var2, cs7Var3);
                }
                int value = cs7Var3.getValue();
                int value2 = cs7Var2.getValue();
                int value3 = cs7Var.getValue();
                z28 z28Var = (z28) afVar.c;
                int i3 = afVar.b;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) afVar.d;
                if (i3 == 8) {
                    int[] iArr = z28Var.y;
                    iArr[0] = value;
                    iArr[1] = value2 + 1;
                    iArr[2] = value3;
                }
                editTextBoldCursor.setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(value3), Integer.valueOf(value2 + 1), Integer.valueOf(value)));
                return;
            case 1:
                mu1 mu1Var = (mu1) obj4;
                TL_account.contentSettings contentsettings = (TL_account.contentSettings) obj;
                cv1 cv1Var = mu1Var.a;
                y0 y0Var = new y0(mu1Var, (ec2) obj3, (byte) 26);
                if (((boolean[]) obj2)[0]) {
                    if (!z && (contentsettings == null || !contentsettings.sensitive_can_change)) {
                        y0Var.a(Boolean.TRUE);
                        return;
                    }
                    Activity parentActivity = cv1Var.getParentActivity();
                    i2 = ((e) cv1Var).currentAccount;
                    ThemeActivity.G0(i2, cv1Var.getResourceProvider(), new y0(mu1Var, y0Var, (byte) 27), parentActivity);
                    return;
                }
                y0Var.a(Boolean.FALSE);
                return;
            default:
                cv1 cv1Var2 = (cv1) obj;
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                pw1 pw1Var = new pw1(cv1Var2, (y57) obj3, (eaa) obj4, (TL_keyboard.KeyboardButtonProto) obj2, twoStepVerificationActivity, this.b);
                twoStepVerificationActivity.a0 = (byte) 0;
                twoStepVerificationActivity.c0 = pw1Var;
                cv1Var2.presentFragment(twoStepVerificationActivity);
                return;
        }
    }

    public rf(mu1 mu1Var, ec2 ec2Var, boolean[] zArr, boolean z, TL_account.contentSettings contentsettings) {
        this.c = mu1Var;
        this.d = ec2Var;
        this.e = zArr;
        this.b = z;
        this.f = contentsettings;
    }

    public rf(eaa eaaVar, boolean z, y57 y57Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, cv1 cv1Var) {
        this.c = eaaVar;
        this.b = z;
        this.d = y57Var;
        this.e = keyboardButtonProto;
        this.f = cv1Var;
    }

    public rf(boolean z, cs7 cs7Var, cs7 cs7Var2, cs7 cs7Var3, af afVar) {
        this.b = z;
        this.c = cs7Var;
        this.d = cs7Var2;
        this.e = cs7Var3;
        this.f = afVar;
    }
}
