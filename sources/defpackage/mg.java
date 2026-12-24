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
public final class mg implements vd, cw2 {
    public final byte a = 1;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public mg(kq kqVar, qh6 qh6Var, t07 t07Var, IOException iOException, boolean z) {
        this.c = kqVar;
        this.d = qh6Var;
        this.e = t07Var;
        this.f = iOException;
        this.b = z;
    }

    @Override
    public final void accept(Object obj) {
        kq kqVar = (kq) this.c;
        ((j77) obj).w(kqVar.b, (f77) kqVar.c, (qh6) this.d, (t07) this.e, (IOException) this.f, this.b);
    }

    @Override
    public final void u(de deVar, int i) {
        int i2;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                uz7 uz7Var = (uz7) obj4;
                uz7 uz7Var2 = (uz7) obj3;
                uz7 uz7Var3 = (uz7) obj2;
                wf wfVar = (wf) obj;
                if (z) {
                    dk.d(uz7Var, uz7Var2, uz7Var3);
                }
                int value = uz7Var3.getValue();
                int value2 = uz7Var2.getValue();
                int value3 = uz7Var.getValue();
                jb8 jb8Var = (jb8) wfVar.c;
                int i3 = wfVar.b;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) wfVar.d;
                if (i3 == 8) {
                    int[] iArr = jb8Var.y;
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
                y0 y0Var = new y0(jv1Var, (yd2) obj3, (byte) 27);
                if (((boolean[]) obj2)[0]) {
                    if (!z && (contentsettings == null || !contentsettings.sensitive_can_change)) {
                        y0Var.a(Boolean.TRUE);
                        return;
                    }
                    Activity parentActivity = zv1Var.getParentActivity();
                    i2 = ((e) zv1Var).currentAccount;
                    ThemeActivity.J0(i2, zv1Var.getResourceProvider(), new y0(jv1Var, y0Var, (byte) 28), parentActivity);
                    return;
                }
                y0Var.a(Boolean.FALSE);
                return;
            default:
                zv1 zv1Var2 = (zv1) obj;
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                ox1 ox1Var = new ox1(zv1Var2, (fc7) obj3, (pia) obj4, (TL_keyboard.KeyboardButtonProto) obj2, twoStepVerificationActivity, this.b);
                twoStepVerificationActivity.Z = (byte) 0;
                twoStepVerificationActivity.b0 = ox1Var;
                zv1Var2.presentFragment(twoStepVerificationActivity);
                return;
        }
    }

    public mg(jv1 jv1Var, yd2 yd2Var, boolean[] zArr, boolean z, TL_account.contentSettings contentsettings) {
        this.c = jv1Var;
        this.d = yd2Var;
        this.e = zArr;
        this.b = z;
        this.f = contentsettings;
    }

    public mg(pia piaVar, boolean z, fc7 fc7Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, zv1 zv1Var) {
        this.c = piaVar;
        this.b = z;
        this.d = fc7Var;
        this.e = keyboardButtonProto;
        this.f = zv1Var;
    }

    public mg(boolean z, uz7 uz7Var, uz7 uz7Var2, uz7 uz7Var3, wf wfVar) {
        this.b = z;
        this.c = uz7Var;
        this.d = uz7Var2;
        this.e = uz7Var3;
        this.f = wfVar;
    }
}
