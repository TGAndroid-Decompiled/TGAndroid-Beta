package defpackage;

import android.content.Context;
import org.telegram.ui.PasscodeActivity;
public final class cj6 extends ik2 {
    public final byte h;
    public final Object n;

    public cj6(byte b, Context context, Object obj) {
        super(context);
        this.h = b;
        this.n = obj;
    }

    @Override
    public final void a() {
        byte b = this.h;
        Object obj = this.n;
        switch (b) {
            case 0:
                ((ej6) obj).h(null);
                return;
            case 1:
                ((yj6) obj).h(null);
                return;
            case 2:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (!passcodeActivity.I) {
                    postDelayed(new sr7(this, (byte) 12), 260L);
                    return;
                } else {
                    passcodeActivity.B0();
                    return;
                }
            default:
                ((nef) obj).K0();
                return;
        }
    }
}
