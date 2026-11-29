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
public final class sg implements fe, tu2 {
    public final byte a = 3;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public sg(kq kqVar, ic6 ic6Var, hv6 hv6Var, IOException iOException, boolean z) {
        this.c = kqVar;
        this.d = ic6Var;
        this.e = hv6Var;
        this.f = iOException;
        this.b = z;
    }

    @Override
    public final void accept(Object obj) {
        kq kqVar = (kq) this.c;
        ((w17) obj).w(kqVar.b, (s17) kqVar.c, (ic6) this.d, (hv6) this.e, (IOException) this.f, this.b);
    }

    @Override
    public final void v(ie ieVar, int i) {
        int i2;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                ns7 ns7Var = (ns7) obj4;
                ns7 ns7Var2 = (ns7) obj3;
                ns7 ns7Var3 = (ns7) obj2;
                cg cgVar = (cg) obj;
                if (z) {
                    jk.d(ns7Var, ns7Var2, ns7Var3);
                }
                int value = ns7Var3.getValue();
                int value2 = ns7Var2.getValue();
                int value3 = ns7Var.getValue();
                j38 j38Var = (j38) cgVar.c;
                int i3 = cgVar.b;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) cgVar.d;
                if (i3 == 8) {
                    int[] iArr = j38Var.y;
                    iArr[0] = value;
                    iArr[1] = value2 + 1;
                    iArr[2] = value3;
                }
                editTextBoldCursor.setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(value3), Integer.valueOf(value2 + 1), Integer.valueOf(value)));
                return;
            case 1:
                jv1 jv1Var = (jv1) obj4;
                TL_account.contentSettings contentsettings = (TL_account.contentSettings) obj;
                zv1 zv1Var = jv1Var.a;
                y0 y0Var = new y0(jv1Var, (bd2) obj3, (byte) 27);
                if (((boolean[]) obj2)[0]) {
                    if (!z && (contentsettings == null || !contentsettings.sensitive_can_change)) {
                        y0Var.a(Boolean.TRUE);
                        return;
                    }
                    Activity parentActivity = zv1Var.getParentActivity();
                    i2 = ((e) zv1Var).currentAccount;
                    ThemeActivity.H0(i2, zv1Var.getResourceProvider(), new y0(jv1Var, y0Var, (byte) 28), parentActivity);
                    return;
                }
                y0Var.a(Boolean.FALSE);
                return;
            default:
                zv1 zv1Var2 = (zv1) obj;
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                mw1 mw1Var = new mw1(zv1Var2, (s67) obj3, (jaa) obj4, (TL_keyboard.KeyboardButtonProto) obj2, twoStepVerificationActivity, this.b);
                twoStepVerificationActivity.a0 = (byte) 0;
                twoStepVerificationActivity.c0 = mw1Var;
                zv1Var2.presentFragment(twoStepVerificationActivity);
                return;
        }
    }

    public sg(jv1 jv1Var, bd2 bd2Var, boolean[] zArr, boolean z, TL_account.contentSettings contentsettings) {
        this.c = jv1Var;
        this.d = bd2Var;
        this.e = zArr;
        this.b = z;
        this.f = contentsettings;
    }

    public sg(jaa jaaVar, boolean z, s67 s67Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, zv1 zv1Var) {
        this.c = jaaVar;
        this.b = z;
        this.d = s67Var;
        this.e = keyboardButtonProto;
        this.f = zv1Var;
    }

    public sg(boolean z, ns7 ns7Var, ns7 ns7Var2, ns7 ns7Var3, cg cgVar) {
        this.b = z;
        this.c = ns7Var;
        this.d = ns7Var2;
        this.e = ns7Var3;
        this.f = cgVar;
    }
}
