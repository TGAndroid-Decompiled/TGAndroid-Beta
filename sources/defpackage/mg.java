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
public final class mg implements vd, ew2 {
    public final byte a = 2;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public mg(kq kqVar, bh6 bh6Var, oz6 oz6Var, IOException iOException, boolean z) {
        this.c = kqVar;
        this.d = bh6Var;
        this.e = oz6Var;
        this.f = iOException;
        this.b = z;
    }

    @Override
    public final void accept(Object obj) {
        kq kqVar = (kq) this.c;
        ((d67) obj).w(kqVar.b, (z57) kqVar.c, (bh6) this.d, (oz6) this.e, (IOException) this.f, this.b);
    }

    @Override
    public final void o(de deVar, int i) {
        int i2;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                oy7 oy7Var = (oy7) obj4;
                oy7 oy7Var2 = (oy7) obj3;
                oy7 oy7Var3 = (oy7) obj2;
                wf wfVar = (wf) obj;
                if (z) {
                    dk.d(oy7Var, oy7Var2, oy7Var3);
                }
                int value = oy7Var3.getValue();
                int value2 = oy7Var2.getValue();
                int value3 = oy7Var.getValue();
                r98 r98Var = (r98) wfVar.c;
                int i3 = wfVar.b;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) wfVar.d;
                if (i3 == 8) {
                    int[] iArr = r98Var.y;
                    iArr[0] = value;
                    iArr[1] = value2 + 1;
                    iArr[2] = value3;
                }
                editTextBoldCursor.setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(value3), Integer.valueOf(value2 + 1), Integer.valueOf(value)));
                return;
            case 1:
                qv1 qv1Var = (qv1) obj4;
                TL_account.contentSettings contentsettings = (TL_account.contentSettings) obj;
                gw1 gw1Var = qv1Var.a;
                y0 y0Var = new y0(qv1Var, (yd2) obj3, (byte) 27);
                if (((boolean[]) obj2)[0]) {
                    if (!z && (contentsettings == null || !contentsettings.sensitive_can_change)) {
                        y0Var.a(Boolean.TRUE);
                        return;
                    }
                    Activity parentActivity = gw1Var.getParentActivity();
                    i2 = ((e) gw1Var).currentAccount;
                    ThemeActivity.J0(i2, gw1Var.getResourceProvider(), new y0(qv1Var, y0Var, (byte) 28), parentActivity);
                    return;
                }
                y0Var.a(Boolean.FALSE);
                return;
            default:
                gw1 gw1Var2 = (gw1) obj;
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                vx1 vx1Var = new vx1(gw1Var2, (ab7) obj3, (qga) obj4, (TL_keyboard.KeyboardButtonProto) obj2, twoStepVerificationActivity, this.b);
                twoStepVerificationActivity.Z = (byte) 0;
                twoStepVerificationActivity.b0 = vx1Var;
                gw1Var2.presentFragment(twoStepVerificationActivity);
                return;
        }
    }

    public mg(qv1 qv1Var, yd2 yd2Var, boolean[] zArr, boolean z, TL_account.contentSettings contentsettings) {
        this.c = qv1Var;
        this.d = yd2Var;
        this.e = zArr;
        this.b = z;
        this.f = contentsettings;
    }

    public mg(qga qgaVar, boolean z, ab7 ab7Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, gw1 gw1Var) {
        this.c = qgaVar;
        this.b = z;
        this.d = ab7Var;
        this.e = keyboardButtonProto;
        this.f = gw1Var;
    }

    public mg(boolean z, oy7 oy7Var, oy7 oy7Var2, oy7 oy7Var3, wf wfVar) {
        this.b = z;
        this.c = oy7Var;
        this.d = oy7Var2;
        this.e = oy7Var3;
        this.f = wfVar;
    }
}
