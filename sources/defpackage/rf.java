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
public final class rf implements ed, ru2 {
    public final byte a = 2;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public rf(jp jpVar, pd6 pd6Var, nw6 nw6Var, IOException iOException, boolean z) {
        this.c = jpVar;
        this.d = pd6Var;
        this.e = nw6Var;
        this.f = iOException;
        this.b = z;
    }

    @Override
    public final void accept(Object obj) {
        jp jpVar = (jp) this.c;
        ((d37) obj).w(jpVar.b, (z27) jpVar.c, (pd6) this.d, (nw6) this.e, (IOException) this.f, this.b);
    }

    @Override
    public final void r(hd hdVar, int i) {
        int i2;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                ou7 ou7Var = (ou7) obj4;
                ou7 ou7Var2 = (ou7) obj3;
                ou7 ou7Var3 = (ou7) obj2;
                af afVar = (af) obj;
                if (z) {
                    ij.d(ou7Var, ou7Var2, ou7Var3);
                }
                int value = ou7Var3.getValue();
                int value2 = ou7Var2.getValue();
                int value3 = ou7Var.getValue();
                j58 j58Var = (j58) afVar.c;
                int i3 = afVar.b;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) afVar.d;
                if (i3 == 8) {
                    int[] iArr = j58Var.y;
                    iArr[0] = value;
                    iArr[1] = value2 + 1;
                    iArr[2] = value3;
                }
                editTextBoldCursor.setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(value3), Integer.valueOf(value2 + 1), Integer.valueOf(value)));
                return;
            case 1:
                yu1 yu1Var = (yu1) obj4;
                TL_account.contentSettings contentsettings = (TL_account.contentSettings) obj;
                ov1 ov1Var = yu1Var.a;
                y0 y0Var = new y0(yu1Var, (yc2) obj3, (byte) 26);
                if (((boolean[]) obj2)[0]) {
                    if (!z && (contentsettings == null || !contentsettings.sensitive_can_change)) {
                        y0Var.a(Boolean.TRUE);
                        return;
                    }
                    Activity parentActivity = ov1Var.getParentActivity();
                    i2 = ((e) ov1Var).currentAccount;
                    ThemeActivity.G0(i2, ov1Var.getResourceProvider(), new y0(yu1Var, y0Var, (byte) 27), parentActivity);
                    return;
                }
                y0Var.a(Boolean.FALSE);
                return;
            default:
                ov1 ov1Var2 = (ov1) obj;
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                bx1 bx1Var = new bx1(ov1Var2, (a87) obj3, (nca) obj4, (TL_keyboard.KeyboardButtonProto) obj2, twoStepVerificationActivity, this.b);
                twoStepVerificationActivity.a0 = (byte) 0;
                twoStepVerificationActivity.c0 = bx1Var;
                ov1Var2.presentFragment(twoStepVerificationActivity);
                return;
        }
    }

    public rf(yu1 yu1Var, yc2 yc2Var, boolean[] zArr, boolean z, TL_account.contentSettings contentsettings) {
        this.c = yu1Var;
        this.d = yc2Var;
        this.e = zArr;
        this.b = z;
        this.f = contentsettings;
    }

    public rf(nca ncaVar, boolean z, a87 a87Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, ov1 ov1Var) {
        this.c = ncaVar;
        this.b = z;
        this.d = a87Var;
        this.e = keyboardButtonProto;
        this.f = ov1Var;
    }

    public rf(boolean z, ou7 ou7Var, ou7 ou7Var2, ou7 ou7Var3, af afVar) {
        this.b = z;
        this.c = ou7Var;
        this.d = ou7Var2;
        this.e = ou7Var3;
        this.f = afVar;
    }
}
