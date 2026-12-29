package defpackage;

import android.app.Activity;
import java.io.IOException;
import java.util.Locale;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class kh implements re, ov2 {
    public final byte a = 1;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public kh(wq wqVar, ih6 ih6Var, y07 y07Var, IOException iOException, boolean z) {
        this.c = wqVar;
        this.d = ih6Var;
        this.e = y07Var;
        this.f = iOException;
        this.b = z;
    }

    @Override
    public final void accept(Object obj) {
        wq wqVar = (wq) this.c;
        ((l77) obj).w(wqVar.b, (h77) wqVar.c, (ih6) this.d, (y07) this.e, (IOException) this.f, this.b);
    }

    @Override
    public final void u(ze zeVar, int i) {
        int i2;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                c08 c08Var = (c08) obj4;
                c08 c08Var2 = (c08) obj3;
                c08 c08Var3 = (c08) obj2;
                tg tgVar = (tg) obj;
                if (z) {
                    qk.d(c08Var, c08Var2, c08Var3);
                }
                int value = c08Var3.getValue();
                int value2 = c08Var2.getValue();
                int value3 = c08Var.getValue();
                mb8 mb8Var = (mb8) tgVar.c;
                int i3 = tgVar.b;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) tgVar.d;
                if (i3 == 8) {
                    int[] iArr = mb8Var.y;
                    iArr[0] = value;
                    iArr[1] = value2 + 1;
                    iArr[2] = value3;
                }
                editTextBoldCursor.setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(value3), Integer.valueOf(value2 + 1), Integer.valueOf(value)));
                return;
            case 1:
                kv1 kv1Var = (kv1) obj4;
                z5d z5dVar = (z5d) obj;
                yv1 yv1Var = kv1Var.a;
                x0 x0Var = new x0(kv1Var, (pd2) obj3, (byte) 27);
                if (((boolean[]) obj2)[0]) {
                    if (!z && (z5dVar == null || !z5dVar.sensitive_can_change)) {
                        x0Var.a(Boolean.TRUE);
                        return;
                    }
                    Activity parentActivity = yv1Var.getParentActivity();
                    i2 = ((e) yv1Var).currentAccount;
                    ThemeActivity.Q0(i2, yv1Var.getResourceProvider(), new x0(kv1Var, x0Var, (byte) 28), parentActivity);
                    return;
                }
                x0Var.a(Boolean.FALSE);
                return;
            default:
                yv1 yv1Var2 = (yv1) obj;
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                mw1 mw1Var = new mw1(yv1Var2, (dc7) obj3, (oha) obj4, (TL_keyboard.KeyboardButtonProto) obj2, twoStepVerificationActivity, this.b);
                twoStepVerificationActivity.c0 = (byte) 0;
                twoStepVerificationActivity.e0 = mw1Var;
                yv1Var2.presentFragment(twoStepVerificationActivity);
                return;
        }
    }

    public kh(kv1 kv1Var, pd2 pd2Var, boolean[] zArr, boolean z, z5d z5dVar) {
        this.c = kv1Var;
        this.d = pd2Var;
        this.e = zArr;
        this.b = z;
        this.f = z5dVar;
    }

    public kh(oha ohaVar, boolean z, dc7 dc7Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, yv1 yv1Var) {
        this.c = ohaVar;
        this.b = z;
        this.d = dc7Var;
        this.e = keyboardButtonProto;
        this.f = yv1Var;
    }

    public kh(boolean z, c08 c08Var, c08 c08Var2, c08 c08Var3, tg tgVar) {
        this.b = z;
        this.c = c08Var;
        this.d = c08Var2;
        this.e = c08Var3;
        this.f = tgVar;
    }
}
