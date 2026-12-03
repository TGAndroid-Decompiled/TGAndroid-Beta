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
public final class ag implements nd, lv2 {
    public final byte a = 3;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public ag(xp xpVar, ke6 ke6Var, hx6 hx6Var, IOException iOException, boolean z) {
        this.c = xpVar;
        this.d = ke6Var;
        this.e = hx6Var;
        this.f = iOException;
        this.b = z;
    }

    @Override
    public final void accept(Object obj) {
        xp xpVar = (xp) this.c;
        ((x37) obj).w(xpVar.b, (t37) xpVar.c, (ke6) this.d, (hx6) this.e, (IOException) this.f, this.b);
    }

    @Override
    public final void n(qd qdVar, int i) {
        int i2;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                fv7 fv7Var = (fv7) obj4;
                fv7 fv7Var2 = (fv7) obj3;
                fv7 fv7Var3 = (fv7) obj2;
                kf kfVar = (kf) obj;
                if (z) {
                    rj.d(fv7Var, fv7Var2, fv7Var3);
                }
                int value = fv7Var3.getValue();
                int value2 = fv7Var2.getValue();
                int value3 = fv7Var.getValue();
                b68 b68Var = (b68) kfVar.c;
                int i3 = kfVar.b;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) kfVar.d;
                if (i3 == 8) {
                    int[] iArr = b68Var.y;
                    iArr[0] = value;
                    iArr[1] = value2 + 1;
                    iArr[2] = value3;
                }
                editTextBoldCursor.setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(value3), Integer.valueOf(value2 + 1), Integer.valueOf(value)));
                return;
            case 1:
                mv1 mv1Var = (mv1) obj4;
                TL_account.contentSettings contentsettings = (TL_account.contentSettings) obj;
                cw1 cw1Var = mv1Var.a;
                y0 y0Var = new y0(mv1Var, (md2) obj3, (byte) 26);
                if (((boolean[]) obj2)[0]) {
                    if (!z && (contentsettings == null || !contentsettings.sensitive_can_change)) {
                        y0Var.a(Boolean.TRUE);
                        return;
                    }
                    Activity parentActivity = cw1Var.getParentActivity();
                    i2 = ((e) cw1Var).currentAccount;
                    ThemeActivity.H0(i2, cw1Var.getResourceProvider(), new y0(mv1Var, y0Var, (byte) 27), parentActivity);
                    return;
                }
                y0Var.a(Boolean.FALSE);
                return;
            default:
                cw1 cw1Var2 = (cw1) obj;
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                px1 px1Var = new px1(cw1Var2, (u87) obj3, (dda) obj4, (TL_keyboard.KeyboardButtonProto) obj2, twoStepVerificationActivity, this.b);
                twoStepVerificationActivity.a0 = (byte) 0;
                twoStepVerificationActivity.c0 = px1Var;
                cw1Var2.presentFragment(twoStepVerificationActivity);
                return;
        }
    }

    public ag(mv1 mv1Var, md2 md2Var, boolean[] zArr, boolean z, TL_account.contentSettings contentsettings) {
        this.c = mv1Var;
        this.d = md2Var;
        this.e = zArr;
        this.b = z;
        this.f = contentsettings;
    }

    public ag(dda ddaVar, boolean z, u87 u87Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, cw1 cw1Var) {
        this.c = ddaVar;
        this.b = z;
        this.d = u87Var;
        this.e = keyboardButtonProto;
        this.f = cw1Var;
    }

    public ag(boolean z, fv7 fv7Var, fv7 fv7Var2, fv7 fv7Var3, kf kfVar) {
        this.b = z;
        this.c = fv7Var;
        this.d = fv7Var2;
        this.e = fv7Var3;
        this.f = kfVar;
    }
}
