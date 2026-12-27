package defpackage;

import android.app.Activity;
import java.io.IOException;
import java.util.Locale;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class mh implements ve, fy2 {
    public final byte a = 1;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public mh(jr jrVar, kn6 kn6Var, p67 p67Var, IOException iOException, boolean z) {
        this.c = jrVar;
        this.d = kn6Var;
        this.e = p67Var;
        this.f = iOException;
        this.b = z;
    }

    @Override
    public final void accept(Object obj) {
        jr jrVar = (jr) this.c;
        ((bd7) obj).x(jrVar.b, (xc7) jrVar.c, (kn6) this.d, (p67) this.e, (IOException) this.f, this.b);
    }

    @Override
    public final void o(df dfVar, int i) {
        int i2;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                c68 c68Var = (c68) obj4;
                c68 c68Var2 = (c68) obj3;
                c68 c68Var3 = (c68) obj2;
                wg wgVar = (wg) obj;
                if (z) {
                    dl.d(c68Var, c68Var2, c68Var3);
                }
                int value = c68Var3.getValue();
                int value2 = c68Var2.getValue();
                int value3 = c68Var.getValue();
                rh8 rh8Var = (rh8) wgVar.c;
                int i3 = wgVar.b;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) wgVar.d;
                if (i3 == 8) {
                    int[] iArr = rh8Var.y;
                    iArr[0] = value;
                    iArr[1] = value2 + 1;
                    iArr[2] = value3;
                }
                editTextBoldCursor.setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(value3), Integer.valueOf(value2 + 1), Integer.valueOf(value)));
                return;
            case 1:
                bx1 bx1Var = (bx1) obj4;
                ahc ahcVar = (ahc) obj;
                rx1 rx1Var = bx1Var.a;
                x0 x0Var = new x0(bx1Var, (wf2) obj3, (byte) 28);
                if (((boolean[]) obj2)[0]) {
                    if (!z && (ahcVar == null || !ahcVar.sensitive_can_change)) {
                        x0Var.a(Boolean.TRUE);
                        return;
                    }
                    Activity parentActivity = rx1Var.getParentActivity();
                    i2 = ((e) rx1Var).currentAccount;
                    ThemeActivity.Q0(i2, rx1Var.getResourceProvider(), new x0(bx1Var, x0Var, (byte) 29), parentActivity);
                    return;
                }
                x0Var.a(Boolean.FALSE);
                return;
            default:
                rx1 rx1Var2 = (rx1) obj;
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                gy1 gy1Var = new gy1(rx1Var2, (vh7) obj3, (wpa) obj4, (TL_keyboard.KeyboardButtonProto) obj2, twoStepVerificationActivity, this.b);
                twoStepVerificationActivity.c0 = (byte) 0;
                twoStepVerificationActivity.e0 = gy1Var;
                rx1Var2.presentFragment(twoStepVerificationActivity);
                return;
        }
    }

    public mh(bx1 bx1Var, wf2 wf2Var, boolean[] zArr, boolean z, ahc ahcVar) {
        this.c = bx1Var;
        this.d = wf2Var;
        this.e = zArr;
        this.b = z;
        this.f = ahcVar;
    }

    public mh(wpa wpaVar, boolean z, vh7 vh7Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, rx1 rx1Var) {
        this.c = wpaVar;
        this.b = z;
        this.d = vh7Var;
        this.e = keyboardButtonProto;
        this.f = rx1Var;
    }

    public mh(boolean z, c68 c68Var, c68 c68Var2, c68 c68Var3, wg wgVar) {
        this.b = z;
        this.c = c68Var;
        this.d = c68Var2;
        this.e = c68Var3;
        this.f = wgVar;
    }
}
