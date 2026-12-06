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
public final class gg implements td, ov2 {
    public final byte a = 2;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public gg(cq cqVar, ze6 ze6Var, xx6 xx6Var, IOException iOException, boolean z) {
        this.c = cqVar;
        this.d = ze6Var;
        this.e = xx6Var;
        this.f = iOException;
        this.b = z;
    }

    @Override
    public final void accept(Object obj) {
        cq cqVar = (cq) this.c;
        ((n47) obj).w(cqVar.b, (j47) cqVar.c, (ze6) this.d, (xx6) this.e, (IOException) this.f, this.b);
    }

    @Override
    public final void r(wd wdVar, int i) {
        int i2;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                ww7 ww7Var = (ww7) obj4;
                ww7 ww7Var2 = (ww7) obj3;
                ww7 ww7Var3 = (ww7) obj2;
                qf qfVar = (qf) obj;
                if (z) {
                    xj.d(ww7Var, ww7Var2, ww7Var3);
                }
                int value = ww7Var3.getValue();
                int value2 = ww7Var2.getValue();
                int value3 = ww7Var.getValue();
                r78 r78Var = (r78) qfVar.c;
                int i3 = qfVar.b;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) qfVar.d;
                if (i3 == 8) {
                    int[] iArr = r78Var.y;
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
                y0 y0Var = new y0(qv1Var, (qd2) obj3, (byte) 26);
                if (((boolean[]) obj2)[0]) {
                    if (!z && (contentsettings == null || !contentsettings.sensitive_can_change)) {
                        y0Var.a(Boolean.TRUE);
                        return;
                    }
                    Activity parentActivity = gw1Var.getParentActivity();
                    i2 = ((e) gw1Var).currentAccount;
                    ThemeActivity.H0(i2, gw1Var.getResourceProvider(), new y0(qv1Var, y0Var, (byte) 27), parentActivity);
                    return;
                }
                y0Var.a(Boolean.FALSE);
                return;
            default:
                gw1 gw1Var2 = (gw1) obj;
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                tx1 tx1Var = new tx1(gw1Var2, (k97) obj3, (vea) obj4, (TL_keyboard.KeyboardButtonProto) obj2, twoStepVerificationActivity, this.b);
                twoStepVerificationActivity.a0 = (byte) 0;
                twoStepVerificationActivity.c0 = tx1Var;
                gw1Var2.presentFragment(twoStepVerificationActivity);
                return;
        }
    }

    public gg(qv1 qv1Var, qd2 qd2Var, boolean[] zArr, boolean z, TL_account.contentSettings contentsettings) {
        this.c = qv1Var;
        this.d = qd2Var;
        this.e = zArr;
        this.b = z;
        this.f = contentsettings;
    }

    public gg(vea veaVar, boolean z, k97 k97Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, gw1 gw1Var) {
        this.c = veaVar;
        this.b = z;
        this.d = k97Var;
        this.e = keyboardButtonProto;
        this.f = gw1Var;
    }

    public gg(boolean z, ww7 ww7Var, ww7 ww7Var2, ww7 ww7Var3, qf qfVar) {
        this.b = z;
        this.c = ww7Var;
        this.d = ww7Var2;
        this.e = ww7Var3;
        this.f = qfVar;
    }
}
