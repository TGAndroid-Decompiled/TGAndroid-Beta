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
public final class ag implements nd, kv2 {
    public final byte a = 3;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public ag(xp xpVar, ue6 ue6Var, rx6 rx6Var, IOException iOException, boolean z) {
        this.c = xpVar;
        this.d = ue6Var;
        this.e = rx6Var;
        this.f = iOException;
        this.b = z;
    }

    @Override
    public final void accept(Object obj) {
        xp xpVar = (xp) this.c;
        ((h47) obj).w(xpVar.b, (d47) xpVar.c, (ue6) this.d, (rx6) this.e, (IOException) this.f, this.b);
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
                pw7 pw7Var = (pw7) obj4;
                pw7 pw7Var2 = (pw7) obj3;
                pw7 pw7Var3 = (pw7) obj2;
                kf kfVar = (kf) obj;
                if (z) {
                    rj.d(pw7Var, pw7Var2, pw7Var3);
                }
                int value = pw7Var3.getValue();
                int value2 = pw7Var2.getValue();
                int value3 = pw7Var.getValue();
                k78 k78Var = (k78) kfVar.c;
                int i3 = kfVar.b;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) kfVar.d;
                if (i3 == 8) {
                    int[] iArr = k78Var.y;
                    iArr[0] = value;
                    iArr[1] = value2 + 1;
                    iArr[2] = value3;
                }
                editTextBoldCursor.setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(value3), Integer.valueOf(value2 + 1), Integer.valueOf(value)));
                return;
            case 1:
                lv1 lv1Var = (lv1) obj4;
                TL_account.contentSettings contentsettings = (TL_account.contentSettings) obj;
                bw1 bw1Var = lv1Var.a;
                y0 y0Var = new y0(lv1Var, (ld2) obj3, (byte) 26);
                if (((boolean[]) obj2)[0]) {
                    if (!z && (contentsettings == null || !contentsettings.sensitive_can_change)) {
                        y0Var.a(Boolean.TRUE);
                        return;
                    }
                    Activity parentActivity = bw1Var.getParentActivity();
                    i2 = ((e) bw1Var).currentAccount;
                    ThemeActivity.H0(i2, bw1Var.getResourceProvider(), new y0(lv1Var, y0Var, (byte) 27), parentActivity);
                    return;
                }
                y0Var.a(Boolean.FALSE);
                return;
            default:
                bw1 bw1Var2 = (bw1) obj;
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                ox1 ox1Var = new ox1(bw1Var2, (e97) obj3, (kea) obj4, (TL_keyboard.KeyboardButtonProto) obj2, twoStepVerificationActivity, this.b);
                twoStepVerificationActivity.a0 = (byte) 0;
                twoStepVerificationActivity.c0 = ox1Var;
                bw1Var2.presentFragment(twoStepVerificationActivity);
                return;
        }
    }

    public ag(lv1 lv1Var, ld2 ld2Var, boolean[] zArr, boolean z, TL_account.contentSettings contentsettings) {
        this.c = lv1Var;
        this.d = ld2Var;
        this.e = zArr;
        this.b = z;
        this.f = contentsettings;
    }

    public ag(kea keaVar, boolean z, e97 e97Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, bw1 bw1Var) {
        this.c = keaVar;
        this.b = z;
        this.d = e97Var;
        this.e = keyboardButtonProto;
        this.f = bw1Var;
    }

    public ag(boolean z, pw7 pw7Var, pw7 pw7Var2, pw7 pw7Var3, kf kfVar) {
        this.b = z;
        this.c = pw7Var;
        this.d = pw7Var2;
        this.e = pw7Var3;
        this.f = kfVar;
    }
}
