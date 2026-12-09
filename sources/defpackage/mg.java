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
public final class mg implements vd, uv2 {
    public final byte a = 2;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public mg(jq jqVar, eg6 eg6Var, cz6 cz6Var, IOException iOException, boolean z) {
        this.c = jqVar;
        this.d = eg6Var;
        this.e = cz6Var;
        this.f = iOException;
        this.b = z;
    }

    @Override
    public final void accept(Object obj) {
        jq jqVar = (jq) this.c;
        ((r57) obj).w(jqVar.b, (n57) jqVar.c, (eg6) this.d, (cz6) this.e, (IOException) this.f, this.b);
    }

    @Override
    public final void m(de deVar, int i) {
        int i2;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                by7 by7Var = (by7) obj4;
                by7 by7Var2 = (by7) obj3;
                by7 by7Var3 = (by7) obj2;
                wf wfVar = (wf) obj;
                if (z) {
                    dk.d(by7Var, by7Var2, by7Var3);
                }
                int value = by7Var3.getValue();
                int value2 = by7Var2.getValue();
                int value3 = by7Var.getValue();
                w88 w88Var = (w88) wfVar.c;
                int i3 = wfVar.b;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) wfVar.d;
                if (i3 == 8) {
                    int[] iArr = w88Var.y;
                    iArr[0] = value;
                    iArr[1] = value2 + 1;
                    iArr[2] = value3;
                }
                editTextBoldCursor.setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(value3), Integer.valueOf(value2 + 1), Integer.valueOf(value)));
                return;
            case 1:
                uv1 uv1Var = (uv1) obj4;
                TL_account.contentSettings contentsettings = (TL_account.contentSettings) obj;
                kw1 kw1Var = uv1Var.a;
                y0 y0Var = new y0(uv1Var, (vd2) obj3, (byte) 27);
                if (((boolean[]) obj2)[0]) {
                    if (!z && (contentsettings == null || !contentsettings.sensitive_can_change)) {
                        y0Var.a(Boolean.TRUE);
                        return;
                    }
                    Activity parentActivity = kw1Var.getParentActivity();
                    i2 = ((e) kw1Var).currentAccount;
                    ThemeActivity.H0(i2, kw1Var.getResourceProvider(), new y0(uv1Var, y0Var, (byte) 28), parentActivity);
                    return;
                }
                y0Var.a(Boolean.FALSE);
                return;
            default:
                kw1 kw1Var2 = (kw1) obj;
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                yx1 yx1Var = new yx1(kw1Var2, (pa7) obj3, (qfa) obj4, (TL_keyboard.KeyboardButtonProto) obj2, twoStepVerificationActivity, this.b);
                twoStepVerificationActivity.a0 = (byte) 0;
                twoStepVerificationActivity.c0 = yx1Var;
                kw1Var2.presentFragment(twoStepVerificationActivity);
                return;
        }
    }

    public mg(uv1 uv1Var, vd2 vd2Var, boolean[] zArr, boolean z, TL_account.contentSettings contentsettings) {
        this.c = uv1Var;
        this.d = vd2Var;
        this.e = zArr;
        this.b = z;
        this.f = contentsettings;
    }

    public mg(qfa qfaVar, boolean z, pa7 pa7Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, kw1 kw1Var) {
        this.c = qfaVar;
        this.b = z;
        this.d = pa7Var;
        this.e = keyboardButtonProto;
        this.f = kw1Var;
    }

    public mg(boolean z, by7 by7Var, by7 by7Var2, by7 by7Var3, wf wfVar) {
        this.b = z;
        this.c = by7Var;
        this.d = by7Var2;
        this.e = by7Var3;
        this.f = wfVar;
    }
}
